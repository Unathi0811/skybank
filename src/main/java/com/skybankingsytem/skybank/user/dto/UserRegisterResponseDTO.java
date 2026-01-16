package com.skybankingsytem.skybank.user.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRegisterResponseDTO {
    private String email;
    private String name;
    private String token;
    private String message;
}
