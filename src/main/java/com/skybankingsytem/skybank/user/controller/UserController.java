package com.skybankingsytem.skybank.user.controller;

//
import com.skybankingsytem.skybank.user.dto.UserLoginDTO;
import com.skybankingsytem.skybank.user.dto.UserLoginResponseDTO;
import com.skybankingsytem.skybank.user.dto.UserRegisterDTO;
import com.skybankingsytem.skybank.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class UserController {

  private final UserService userService;

    @PostMapping("/register")
    public UserLoginResponseDTO register(@Valid @RequestBody UserRegisterDTO registerDTO){
       return userService.registerUser(registerDTO);
    }

    @PostMapping("/login")
    public UserLoginResponseDTO login(@Valid @RequestBody UserLoginDTO loginDTO){
       return userService.logiUser(loginDTO);
    }
}
