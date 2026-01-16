package com.skybankingsytem.skybank.user.controller;

import com.skybankingsytem.skybank.common.response.ApiResponse;
import com.skybankingsytem.skybank.user.dto.UserLoginDTO;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterResponseDTO;
import com.skybankingsytem.skybank.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    //The controller does not implement business logic, that's I need the service which contains my rules
    private final UserService userService;

    //listen for a post-request to "/register"
    @PostMapping("/login")
    public ApiResponse<UserLoginResponseDTO> login(
            @Valid @RequestBody UserLoginDTO dto) {

        return ApiResponse.success(userService.logiUser(dto));
    }


    //listen for a post-request to "/login"
    @PostMapping("/register")
    public ApiResponse<UserRegisterResponseDTO> register(
            @Valid @RequestBody UserRegisterDTO dto) {

        return ApiResponse.success(userService.registerUser(dto));
    }

}