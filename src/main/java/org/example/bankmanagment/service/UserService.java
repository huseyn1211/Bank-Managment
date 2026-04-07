package org.example.bankmanagment.service;

import lombok.RequiredArgsConstructor;
import org.example.bankmanagment.dto.authDto.AuthResponseDto;
import org.example.bankmanagment.dto.kafka.UserEvent;
import org.example.bankmanagment.dto.user.UserLoginRequestDto;
import org.example.bankmanagment.dto.user.UserRegisterRequestDto;
import org.example.bankmanagment.dto.user.UserResponseDto;
import org.example.bankmanagment.entity.UserEntity;
import org.example.bankmanagment.exception.InvalidCredentialsException;
import org.example.bankmanagment.exception.UserNotFoundException;
import org.example.bankmanagment.jwt.JwtUtil;
import org.example.bankmanagment.kafka.KafkaProducer;
import org.example.bankmanagment.mapper.UserMapper;
import org.example.bankmanagment.repository.UserRepository;
import org.example.bankmanagment.util.AppConstants;
import org.example.bankmanagment.util.ErrorMessages;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RedisTemplate<String, Object> redisTemplate;
    private final KafkaProducer kafkaProducer;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public UserResponseDto register(UserRegisterRequestDto userRegisterDto) {
        UserEntity user = userMapper.toEntity(userRegisterDto);
        user.setPassword(passwordEncoder.encode(userRegisterDto.getPassword()));

        UserEntity savedUser = userRepository.save(user);
        UserResponseDto response = userMapper.toDto(savedUser);

        cacheUser(user.getFin(), response);
        sendKafkaEvent(user.getFin(), AppConstants.ACTION_REGISTER, ErrorMessages.USER_REGISTERED_SUCCESS);

        return response;
    }

    @Transactional(readOnly = true)
    public UserResponseDto login(UserLoginRequestDto loginRequest) {
        String cacheKey = buildCacheKey(loginRequest.getFin());

        UserResponseDto cachedUser = (UserResponseDto) redisTemplate.opsForValue().get(cacheKey);
        if (cachedUser != null) {
            return cachedUser;
        }

        UserEntity user = findUserByFin(loginRequest.getFin());
        validatePassword(loginRequest.getPassword(), user.getPassword());

        UserResponseDto response = userMapper.toDto(user);
        cacheUser(user.getFin(), response);
        sendKafkaEvent(user.getFin(), AppConstants.ACTION_LOGIN, ErrorMessages.USER_LOGIN_SUCCESS);

        return response;
    }

    @Transactional(readOnly = true)
    public AuthResponseDto loginWithJwt(UserLoginRequestDto loginRequest) {
        String cacheKey = buildCacheKey(loginRequest.getFin());
        UserResponseDto cachedUser = (UserResponseDto) redisTemplate.opsForValue().get(cacheKey);

        UserEntity user = findUserByFin(loginRequest.getFin());
        validatePassword(loginRequest.getPassword(), user.getPassword());

        if (cachedUser == null) {
            UserResponseDto responseDto = userMapper.toDto(user);
            cacheUser(user.getFin(), responseDto);
        }

        sendKafkaEvent(user.getFin(), AppConstants.ACTION_LOGIN_JWT, ErrorMessages.USER_LOGIN_JWT_SUCCESS);

        String token = jwtUtil.generateToken(user.getFin());

        return AuthResponseDto.builder()
                .fin(user.getFin())
                .name(user.getName())
                .email(user.getEmail())
                .token(token)
                .build();
    }

    public UserEntity findByFin(String fin) {
        return findUserByFin(fin);
    }

    private UserEntity findUserByFin(String fin) {
        return userRepository.findByFin(fin)
                .orElseThrow(() -> new UserNotFoundException(fin));
    }

    private void validatePassword(String rawPassword, String encodedPassword) {
        if (!passwordEncoder.matches(rawPassword, encodedPassword)) {
            throw new InvalidCredentialsException();
        }
    }

    private String buildCacheKey(String fin) {
        return AppConstants.REDIS_USER_KEY_PREFIX + fin;
    }

    private void cacheUser(String fin, UserResponseDto response) {
        redisTemplate.opsForValue().set(buildCacheKey(fin), response);
    }

    private void sendKafkaEvent(String fin, String action, String message) {
        kafkaProducer.sendUserEvent(UserEvent.builder()
                .fin(fin)
                .action(action)
                .status(AppConstants.STATUS_SUCCESS)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build());
    }
}
