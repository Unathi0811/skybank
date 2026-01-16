package com.skybankingsytem.skybank.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Builder
@Getter
@Setter
@AllArgsConstructor
//This UserLoginDTO is a Data Transfer Object that represents the information the app sends to the backend when a user attempts to log in.
public class UserLoginDTO {
    @Email
            @NotBlank
    @Length(min = 6,max = 20)
    String email;

    @Length(min = 6,max = 20)
    String password;
}
