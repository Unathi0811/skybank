package com.skybankingsytem.skybank.user.service;

import com.skybankingsytem.skybank.common.exception.BankException;
import com.skybankingsytem.skybank.security.JwtService;
import com.skybankingsytem.skybank.user.dto.UserLoginDTO;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.enums.UserRole;
import com.skybankingsytem.skybank.user.model.User;
import com.skybankingsytem.skybank.user.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;


import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class UserService {

    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;


    public UserLoginResponseDTO logiUser(UserLoginDTO loginDTO) {
        User user = userRepo.findByEmail(loginDTO.getEmail()).orElseThrow(() -> new BankException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new BankException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());


        return buildResponseDTO(user, token);
    }

    public UserLoginResponseDTO registerUser(UserRegisterDTO registerDTO) {

        // Do shinanigans
        Optional<User> user = userRepo.findByEmail(registerDTO.getEmail());

        if (user.isPresent()) {
            throw new BankException(HttpStatus.UNAUTHORIZED, "User already exist");
        }

        String password = passwordEncoder.encode(registerDTO.getPassword());

        User newUser = new User();
        newUser.setRole(UserRole.CUSTOMER);
        newUser.setEmail(newUser.getEmail());
        newUser.setPassword(password);

        userRepo.save(newUser);


        String token = jwtService.generateToken(newUser.getEmail(), newUser.getRole().name());


        return buildResponseDTO(newUser, token);

    }

    private UserLoginResponseDTO buildResponseDTO(User user, String token) {
        return UserLoginResponseDTO.builder().token(token).name(user.getEmail()).email(user.getEmail()).build();
    }

}
