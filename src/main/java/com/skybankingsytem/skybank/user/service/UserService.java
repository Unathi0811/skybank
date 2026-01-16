package com.skybankingsytem.skybank.user.service;

import com.skybankingsytem.skybank.common.exception.BankException;
import com.skybankingsytem.skybank.security.JwtService;
import com.skybankingsytem.skybank.user.dto.UserLoginDTO;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterResponseDTO;
import com.skybankingsytem.skybank.user.enums.UserRole;
import com.skybankingsytem.skybank.user.mapper.UserMapper;
import com.skybankingsytem.skybank.user.model.User;
import com.skybankingsytem.skybank.user.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserLoginResponseDTO logiUser(UserLoginDTO loginDTO) {

        User user = userRepo.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new BankException(
                        HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new BankException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return userMapper.toLoginResponseDTO(user, token);
    }

    public UserRegisterResponseDTO registerUser(UserRegisterDTO registerDTO) {

        if (userRepo.findByEmail(registerDTO.getEmail()).isPresent()) {
            throw new BankException(HttpStatus.CONFLICT, "User already exists");
        }

        User user = new User();
        user.setEmail(registerDTO.getEmail());
        user.setName(registerDTO.getName());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setRole(UserRole.CUSTOMER);

        userRepo.save(user);

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());

        return userMapper.toRegisterResponseDTO(user, token);
    }

}
