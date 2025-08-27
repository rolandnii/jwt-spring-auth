package org.rolandnii.jwt_auth.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Permission {
    ADMINREAD("admin:read"),
    ADMINWRITE("admin:write");

    @Getter
    private final String value;

}
