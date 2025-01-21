package com.maxim.securitytinyservice.model.user;

import com.maxim.securitytinyservice.model.user.mapper.UserMapper;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Delegate;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserMapperImplementation implements UserMapper {



    @Delegate(excludes = )
    UserMapper userMapper;


}
