package com.maxim.securitytinyservice.model.user.mapper;

import com.maxim.securitytinyservice.model.user.User;
import com.maxim.securitytinyservice.model.user.dao.UserDao;
import com.maxim.securitytinyservice.model.user.dto.UserDtoPrivate;

public interface UserMapper {

    UserDao toDao(User user);

    UserDao toDao(UserDtoPrivate userDtoPrivate);

}
