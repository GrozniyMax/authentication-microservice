package com.maxim.securitytinyservice.service.userDetailsService;


import com.maxim.securitytinyservice.database.repos.UserRepository;
import com.maxim.securitytinyservice.model.user.User;
import com.maxim.securitytinyservice.model.user.mapper.UserMapper;
import com.maxim.securitytinyservice.model.user.dao.UserDao;
import com.maxim.securitytinyservice.model.user.dto.UserDtoPrivate;
import com.maxim.securitytinyservice.service.userDetailsService.exception.NoSuchUserException;
import com.maxim.securitytinyservice.service.userDetailsService.exception.UserAlreadyExistsException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CustomJdbcUserDetailsService implements UserDetailsService {

    UserRepository userRepository;
    UserMapper userMapper;

    public void createUser(UserDao userDao) {
        if (userRepository.findByUsername(userDao.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException(userDao.getUsername());
        }
        userRepository.save(userDao);
    }

    public void createUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException(user.getUsername());
        }
        userRepository.save(userMapper.toDao(user));
    }

    public void createUser(UserDtoPrivate userDtoPrivate) {
        if (userRepository.findByUsername(userDtoPrivate.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException(userDtoPrivate.getUsername());
        }
        var userToSave = userMapper.toDao(userDtoPrivate);
        userRepository.save(userToSave);
    }

    public void updateUser(User user) {
        userRepository.findByUsername(user.getUsername()).ifPresentOrElse(
                (userDao -> {
                    var user1 = userMapper.toUser(userDao);
                    user1.setEmail(user.getEmail());
                    user1.setAuthorities(user.getAuthorities());
                }),
                ()->{throw new NoSuchUserException(user.getUsername());}
        );
    }

    public void deleteUser(String username) {
        userRepository.delete(userRepository.findByUsername(username).orElseThrow(() -> new NoSuchUserException(username)));
    }

    public void changePassword(String newPassword, UserDetails principal) {
        var user = userRepository.findByUsername(principal.getUsername())
                .orElseThrow(() -> new NoSuchUserException(principal.getUsername()));

        user.setPassword(newPassword);
        userRepository.save(user);
    }

    public boolean userExists(String username) {
        return userRepository.findByUsername(username).isPresent();
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userMapper.toUser(
                userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username)));
    }
}
