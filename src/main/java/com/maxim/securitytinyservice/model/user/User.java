package com.maxim.securitytinyservice.model.user;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User implements UserDetails {

    String username;

    String email;

    String password;

    Collection<Authority> authorities;

    // some extra data
}
