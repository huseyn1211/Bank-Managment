package org.example.bankmanagment.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bankmanagment.dto.authDto.AuthResponseDto;
import org.example.bankmanagment.dto.user.UserLoginRequestDto;
import org.example.bankmanagment.dto.user.UserRegisterRequestDto;
import org.example.bankmanagment.dto.user.UserResponseDto;
import org.example.bankmanagment.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody UserRegisterRequestDto request) {
        UserResponseDto registeredUser = userService.register(request);
        return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody UserLoginRequestDto request) {
        AuthResponseDto response = userService.loginWithJwt(request);
        return ResponseEntity.ok(response);
    }
}
