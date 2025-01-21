package com.maxim.securitytinyservice.model.user.dao;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table("authorities")
@RequiredArgsConstructor
public class AuthorityDao {

    @NonNull
    String authority;
}
