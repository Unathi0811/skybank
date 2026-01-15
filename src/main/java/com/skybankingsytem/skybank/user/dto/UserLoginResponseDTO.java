package com.skybankingsytem.skybank.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
public class UserLoginResponseDTO {
    String email;
    String name;
    String token;
    String status;
}
