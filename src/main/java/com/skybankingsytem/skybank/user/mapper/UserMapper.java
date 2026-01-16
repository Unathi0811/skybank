package com.skybankingsytem.skybank.user.mapper;

import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    /**
     * Converts a User entity to UserLoginResponseDTO
     */
    public UserLoginResponseDTO toLoginResponseDTO(User user, String token) {
        return UserLoginResponseDTO.builder()
                .email(user.getEmail())
                .name(user.getName() != null ? user.getName() : user.getEmail())
                .token(token)
                .build();
    }
}
