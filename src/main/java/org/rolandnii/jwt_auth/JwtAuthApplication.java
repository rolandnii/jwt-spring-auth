package org.rolandnii.jwt_auth;


import lombok.RequiredArgsConstructor;
import org.rolandnii.jwt_auth.config.JwtProps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@RequiredArgsConstructor
@EnableConfigurationProperties({JwtProps.class})
public class JwtAuthApplication {



    public static void main(String[] args) {
        SpringApplication.run(JwtAuthApplication.class, args);
    }
}
