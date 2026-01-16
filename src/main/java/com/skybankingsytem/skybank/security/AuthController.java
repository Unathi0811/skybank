package com.skybankingsytem.skybank.security;

import com.skybankingsytem.skybank.common.response.ApiResponse;
import com.skybankingsytem.skybank.user.dto.UserLoginDTO;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterResponseDTO;
import com.skybankingsytem.skybank.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ApiResponse<UserLoginResponseDTO> login(
            @Valid @RequestBody UserLoginDTO dto) {

        return ApiResponse.success(userService.logiUser(dto));
    }


    @PostMapping("/register")
    public ApiResponse<UserRegisterResponseDTO> register(
            @Valid @RequestBody UserRegisterDTO dto) {

        return ApiResponse.success(userService.registerUser(dto));
    }
}
