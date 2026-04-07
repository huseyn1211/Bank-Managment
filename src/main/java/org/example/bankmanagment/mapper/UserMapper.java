package org.example.bankmanagment.mapper;

import org.example.bankmanagment.dto.user.UserRegisterRequestDto;
import org.example.bankmanagment.dto.user.UserResponseDto;
import org.example.bankmanagment.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDto toDto(UserEntity user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    @Mapping(target = "password", ignore = true)
    UserEntity toEntity(UserRegisterRequestDto userRegisterRequestDto);
}