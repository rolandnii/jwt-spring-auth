package org.rolandnii.jwt_auth.exceptions.response;

import lombok.*;
import org.springframework.stereotype.Component;

@Getter
@Component
@Builder
public class ErrorResponse {

    private  String message;
    private  Integer statusCode;
    private  Object errors;

    public ErrorResponse(String message, Integer statusCode, Object errors) {
        this.message = message;
        this.statusCode = statusCode;
        this.errors = errors;
    }

    public ErrorResponse() {

    }

    public ErrorResponse setMessage(String message) {
        this.message = message;
        return this;

    }

    public ErrorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;

    }

    public ErrorResponse setErrors(Object errors) {
        this.errors = errors;

        return this;
    }

  public static ErrorResponse newInstance( ) {

        return new ErrorResponse();
    }
}
