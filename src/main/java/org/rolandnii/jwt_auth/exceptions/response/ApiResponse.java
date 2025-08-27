package org.rolandnii.jwt_auth.exceptions.response;

import lombok.Builder;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Getter
@Component
@Builder
public class ApiResponse {

    private  String message;
    private  Integer statusCode;
    private  Object data;

    public ApiResponse(String message, Integer statusCode, Object data) {
        this.message = message;
        this.statusCode = statusCode;
        this.data = data;
    }

    public ApiResponse() {

    }

    public ApiResponse setMessage(String message) {
        this.message = message;
        return this;

    }

    public ApiResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;

    }

    public ApiResponse setData(Object data) {
        this.data = data;

        return this;
    }

    public static ApiResponse newInstance( ) {

        return new ApiResponse();
    }
}
