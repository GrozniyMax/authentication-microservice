package com.maxim.securitytinyservice.model.user;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NonNull;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.GrantedAuthority;


@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Authority implements GrantedAuthority {

    @NonNull
    String authority;

    @Override
    public String getAuthority() {
        return authority;
    }
}
