package org.rolandnii.jwt_auth.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;


@Setter
@Getter
@ConfigurationProperties(prefix = "app.jwt")
public class JwtProps {
    private String key;
    private AccessToken accessToken;
    private RefreshToken refreshToken;


    public SecretKey getSecretKey() {

        return new SecretKeySpec(key.getBytes(), "HmacSHA256");
    }

    public byte[] keyAsBytes() {

        return  key.getBytes(StandardCharsets.UTF_8);
    }

}
