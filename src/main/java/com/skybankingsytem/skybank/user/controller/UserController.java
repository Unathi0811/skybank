package com.skybankingsytem.skybank.user.controller;

import com.skybankingsytem.skybank.common.response.ApiResponse;
import com.skybankingsytem.skybank.user.dto.UserLoginDTO;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    //The controller does not implement business logic, that's I need the service which contains my rules
    private final UserService userService;

    //listen for a post-request to "/register"
    @PostMapping("/register")
    public ApiResponse<UserLoginResponseDTO> register(
            //
            @RequestBody UserRegisterDTO dto
        ) {

        return ApiResponse.success(userService.registerUser(dto));
    }

    //listen for a post-request to "/login"
    @PostMapping("/login")
    public ApiResponse<UserLoginResponseDTO> login(
            @RequestBody UserLoginDTO dto) {

        return ApiResponse.success(userService.logiUser(dto));
    }
}