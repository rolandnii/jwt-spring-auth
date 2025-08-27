package org.rolandnii.jwt_auth.exceptions;

import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.rolandnii.jwt_auth.exceptions.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionsHandler {

    private final Logger logger = Logger.getLogger(getClass().getName());
    private final ErrorResponse errorResponse;




    @ExceptionHandler({ AuthenticationException.class, AccessDeniedException.class})
    public ResponseEntity<ErrorResponse> jwtException(JwtException e) {

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(
                        errorResponse
                                .setMessage("not authorized")
                                .setStatusCode(HttpStatus.UNAUTHORIZED.value())
                                .setErrors(null)
                );
    }


    @ExceptionHandler(UserAuthException.class)
    public ResponseEntity<ErrorResponse> failedAuthentication(UserAuthException e) {

        return ResponseEntity.status(e.getStatusCode())
                .body(
                        errorResponse
                                .setMessage(e.getMessage())
                                .setStatusCode(e.getStatusCode())
                                .setErrors(e.getBody())
                );
    }


    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFound( NoResourceFoundException e ) {
        logger.info(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(
                        errorResponse
                                .setMessage("not found")
                                .setStatusCode(HttpStatus.NOT_FOUND.value())
                                .setErrors(null)
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> serverError( Exception e ) {

        logger.info(e.getLocalizedMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        errorResponse
                                .setMessage("internal server error")
                                .setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                                .setErrors(null)
                );
    }
}
