package com.skybankingsytem.skybank.user.mapper;

import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterResponseDTO;
import com.skybankingsytem.skybank.user.model.User;

public interface UserMapper {

    UserLoginResponseDTO toLoginResponseDTO(User user, String token);

    UserRegisterResponseDTO toRegisterResponseDTO(User user, String token);
}
