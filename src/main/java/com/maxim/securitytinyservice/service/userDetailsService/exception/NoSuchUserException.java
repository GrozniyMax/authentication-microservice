package com.maxim.securitytinyservice.service.userDetailsService.exception;

import java.util.NoSuchElementException;

public class NoSuchUserException extends NoSuchElementException {
    public NoSuchUserException() {
        super();
    }

    public NoSuchUserException(String s, Throwable cause) {
        super(s, cause);
    }

    public NoSuchUserException(Throwable cause) {
        super(cause);
    }

    public NoSuchUserException(String s) {
        super(s);
    }
}
