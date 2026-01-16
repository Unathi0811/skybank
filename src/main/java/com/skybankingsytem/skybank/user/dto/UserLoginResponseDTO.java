package com.skybankingsytem.skybank.user.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor // Added this
//UserLoginResponseDTO is a Data Transfer Object that represents the information the backend sends back to the client after a user successfully logs in or registers.
public class UserLoginResponseDTO {
    private String email;
    private String name;
    private String token;
    private String status;
}
