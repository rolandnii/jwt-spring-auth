package org.rolandnii.jwt_auth.exceptions;

import lombok.Getter;
import org.springframework.stereotype.Component;


@Getter
public class UserAuthException extends RuntimeException {

    private final Object body;
    private final Integer statusCode;


    public UserAuthException(String message, Object body) {
        super(message);
        this.body = body;
        this.statusCode = 422;
    }

    public UserAuthException(String message, Object body, Integer statusCode) {
        super(message);
        this.body = body;
        this.statusCode = statusCode;
    }

    public UserAuthException(String message) {
        super(message);
        this.statusCode = 422;
        this.body = null;
    }
}
