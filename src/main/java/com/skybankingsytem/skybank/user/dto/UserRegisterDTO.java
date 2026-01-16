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
//UserRegisterDTO is a Data Transfer Object representing the information the app sends when a user registers.
public class UserRegisterDTO {
    String name;

    //I use these to validate the fields before the data reaches my service.
    @Email
    @NotBlank
    @Length(min = 6,max = 20)
    String email;

    @Length(min = 6,max = 20)
    String password;

    //Converts the DTO into a User entity that can be stored in the database.
    @JsonIgnore
    public User toUser(){
        return User.builder()
//                .name(name)
                .build();
    }
}
