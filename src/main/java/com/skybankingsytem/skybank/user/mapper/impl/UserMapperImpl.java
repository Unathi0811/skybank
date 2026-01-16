package com.skybankingsytem.skybank.user.mapper.impl;

import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterResponseDTO;
import com.skybankingsytem.skybank.user.mapper.UserMapper;
import com.skybankingsytem.skybank.user.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserLoginResponseDTO toLoginResponseDTO(User user, String token) {
        return UserLoginResponseDTO.builder()
                .email(user.getEmail())
                .name(user.getName() != null ? user.getName() : user.getEmail())
                .token(token)
                .build();
    }

    @Override
    public UserRegisterResponseDTO toRegisterResponseDTO(User user, String token) {
        return UserRegisterResponseDTO.builder()
                .email(user.getEmail())
                .name(user.getName())
                .token(token)
                .message("Account created successfully")
                .build();
    }
}
