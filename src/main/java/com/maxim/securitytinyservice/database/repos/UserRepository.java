package com.maxim.securitytinyservice.database.repos;

import com.maxim.securitytinyservice.model.user.dao.UserDao;
import org.mapstruct.control.MappingControl;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserDao, Long> {

    Optional<UserDao> findByUsername(String username);

}
