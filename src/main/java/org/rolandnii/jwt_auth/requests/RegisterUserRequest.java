package org.rolandnii.jwt_auth.requests;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RegisterUserRequest(

        String username,
        String password,
//        @JsonProperty("first_name")
        String firstName,
//        @JsonProperty("last_name")
        String lastName

) {
}
