package com.maxim.securitytinyservice.model.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.lang.NonNull;

import java.util.List;

@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDtoPrivate {

    @NotNull
    @NotBlank
    @Size(max = 50)
    String username;

    @NotNull
    @NotBlank
    @Size(max = 500)
    String password;

    @NotNull
    @NotBlank
    @Email
    String email;

    List<String> authorities;

}
