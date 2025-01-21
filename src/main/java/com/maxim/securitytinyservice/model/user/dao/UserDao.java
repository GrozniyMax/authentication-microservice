package com.maxim.securitytinyservice.model.user.dao;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Collection;

@Getter
@Setter
@Table("users")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDao {

    @Id
    long id;

    String username;

    String password;

    String email;

    @MappedCollection(idColumn = "user_id", keyColumn = "user_id")
    Collection<AuthorityDao> authorities;

}
