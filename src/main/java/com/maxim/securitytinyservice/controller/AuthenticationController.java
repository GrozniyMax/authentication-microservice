package com.maxim.securitytinyservice.controller;

import com.maxim.securitytinyservice.dto.JwtTokenDto;
import com.maxim.securitytinyservice.dto.LoginRequestDto;
import com.maxim.securitytinyservice.model.user.User;
import com.maxim.securitytinyservice.model.user.mapper.UserMapper;
import com.maxim.securitytinyservice.model.user.dto.UserDtoPrivate;
import com.maxim.securitytinyservice.service.JwtTokenService;
import com.maxim.securitytinyservice.service.userDetailsService.CustomJdbcUserDetailsService;
import com.maxim.securitytinyservice.service.userDetailsService.exception.NoSuchUserException;
import com.maxim.securitytinyservice.service.userDetailsService.exception.UserAlreadyExistsException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Log4j2
@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {

    UserMapper userMapper;
    CustomJdbcUserDetailsService userDetailsService;
    AuthenticationManager authenticationManager;
    JwtTokenService tokenService;

    @PostMapping("/register")
    public JwtTokenDto register(@RequestBody UserDtoPrivate newUser) {
        if (newUser.getAuthorities() == null || newUser.getAuthorities().isEmpty()) {
            newUser.setAuthorities(List.of("ROLE_USER"));
        }

        userDetailsService.createUser(newUser);
        return new JwtTokenDto(tokenService.generateToken(userMapper.toUser(newUser)));
    }


    @PostMapping("/login")
    public JwtTokenDto login(@RequestBody LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequestDto.getUsername(),
                loginRequestDto.getPassword()
        ));

        if (!authentication.isAuthenticated()) {
            throw new NoSuchUserException("User with name %s not found".formatted(loginRequestDto.getUsername()));
        }

        return new JwtTokenDto(tokenService.generateToken(
                userDetailsService.loadUserByUsername(loginRequestDto.getUsername())));
    }

    @GetMapping("/me")
    public UserDtoPrivate accountInfo(@AuthenticationPrincipal User user) {
        return userMapper.toPrivateDto(user);
    }

    @ExceptionHandler({NoSuchUserException.class})
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String handle(NoSuchUserException e) {
        return "Sing in failed due to %s".formatted(e.getMessage());
    }

    @ExceptionHandler({UserAlreadyExistsException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handle(UserAlreadyExistsException e) {
        return "User %s already exists".formatted(e);
    }

}
