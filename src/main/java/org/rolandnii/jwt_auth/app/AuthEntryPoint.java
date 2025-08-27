package org.rolandnii.jwt_auth.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.rolandnii.jwt_auth.exceptions.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;
import java.util.Objects;

public class AuthEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        if (Objects.isNull(authException)) return;

        ObjectMapper mapper = new ObjectMapper();
        final int status = HttpStatus.UNAUTHORIZED.value();
        var errorResponse = ErrorResponse.newInstance()
                .setErrors(null)
                .setMessage("unauthenticated")
                .setStatusCode(status);

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(status);
        response.getWriter().write(mapper.writeValueAsString(errorResponse));
    }
}
