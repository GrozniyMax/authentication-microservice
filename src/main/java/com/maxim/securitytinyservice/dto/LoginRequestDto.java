package com.maxim.securitytinyservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoginRequestDto {

    @NotNull
    @NotBlank
    @Size(max = 50)
    String username;

    @NotNull
    @NotBlank
    @Size(max = 500)
    String password;

}
