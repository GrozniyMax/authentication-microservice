package com.maxim.securitytinyservice.service.userDetailsService.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String username) {
        super(username);
    }
}
