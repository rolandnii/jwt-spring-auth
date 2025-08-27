package org.rolandnii.jwt_auth.config;

import lombok.Getter;
import lombok.Setter;

import java.time.temporal.ChronoUnit;


@Setter
@Getter
public class AccessToken {
    private Long duration;
    private ChronoUnit unit;
}
