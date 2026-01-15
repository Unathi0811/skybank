package com.skybankingsytem.skybank.user.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.skybankingsytem.skybank.user.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.validator.constraints.Length;

@Builder
@Getter
@Setter
@AllArgsConstructor
public class UserRegisterDTO {
    String name;

    @Email
    @NotBlank
    @Length(min = 6,max = 20)
    String email;

    @Length(min = 6,max = 20)
    String password;

    @JsonIgnore
    public User toUser(){
        return User.builder()
//                .name(name)
                .build();
    }
}
