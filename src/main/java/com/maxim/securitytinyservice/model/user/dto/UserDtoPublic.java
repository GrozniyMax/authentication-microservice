package com.maxim.securitytinyservice.model.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDtoPublic {

    @NotBlank
    @Size(max = 50)
    String username;

    @NotBlank
    @Email
    String email;

    List<String> authorities;

}
