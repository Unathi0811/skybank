package com.skybankingsytem.skybank.security;

import com.skybankingsytem.skybank.common.response.ApiResponse;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    //The controller does not implement business logic, that's I need the service which contains my rules
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ApiResponse<UserLoginResponseDTO> register(
            @RequestBody UserRegisterDTO dto) {

        return ApiResponse.success(userService.registerUser(dto));
    }

}
