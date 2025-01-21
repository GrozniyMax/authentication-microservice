package com.maxim.securitytinyservice.model.user.mapper;

import com.maxim.securitytinyservice.model.user.Authority;
import com.maxim.securitytinyservice.model.user.User;
import com.maxim.securitytinyservice.model.user.dao.AuthorityDao;
import com.maxim.securitytinyservice.model.user.dao.UserDao;
import com.maxim.securitytinyservice.model.user.dto.UserDtoPrivate;
import com.maxim.securitytinyservice.model.user.dto.UserDtoPublic;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
interface MapstructUserMapper {

    User toUser(UserDao userDao);

    User toUser(UserDtoPrivate userDtoPrivate);

    UserDtoPublic toPublicDto(User user);

    UserDtoPrivate toPrivateDto(User user);

    AuthorityDao toAuthorityDao(Authority authority);

    Authority toAuthority(AuthorityDao authorityDao);

    default String authorityToString(Authority authority) {
        return authority.getAuthority();
    }

    default Authority stringToAuthority(String authority) {
        return new Authority(authority);
    }

}
