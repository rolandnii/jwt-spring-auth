package org.rolandnii.jwt_auth.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.rolandnii.jwt_auth.config.JwtProps;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;


@Service
public class JwtService {

    private final JwtProps jwtKeyProps;

    public JwtService(JwtProps jwtKeyProps) {
        this.jwtKeyProps = jwtKeyProps;
    }

    private SecretKey getSigningKey() {

        return new SecretKeySpec(
                jwtKeyProps.keyAsBytes(),
                "HmacSHA256"
        );
    }

    public Claims getAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public <T> T getClaim(String token, Function<Claims, T> claimResolver) {
        Claims claims = getAllClaims(token);

        return claimResolver.apply(claims);
    }

    public String getUsername(String token) {

        return getClaim(token, Claims::getSubject);
    }

    // generate token && valid

    private String buildToken(
            Map<String, ?> claims,
            UserDetails user,
            boolean isRefreshToken
    ) {

        Instant now = Instant.now();

        return Jwts.builder()
                .claims(claims)
                .subject(user.getUsername())
                .issuedAt(Date.from(now))
                .expiration(buildExpiryDate(now, isRefreshToken))
                .signWith(getSigningKey(), Jwts.SIG.HS256)
                .compact();
    }

    private Date buildExpiryDate( Instant issuedAt,boolean isRefreshToken) {

        return isRefreshToken ? refreshTokenExpiryDate(issuedAt) : accessTokenExpiryDate(issuedAt);

    }

    private  Date refreshTokenExpiryDate(Instant issuedAt) {

        return  Date.from(issuedAt.plus(jwtKeyProps.getRefreshToken().getDuration(),jwtKeyProps.getRefreshToken().getUnit() ));
    }

    private  Date accessTokenExpiryDate(Instant issuedAt) {

        return  Date.from(issuedAt.plus(jwtKeyProps.getAccessToken().getDuration(),jwtKeyProps.getAccessToken().getUnit() ));
    }

    private String buildUserScopeClaim(UserDetails user) {

        return Objects.nonNull(user) ? user.getAuthorities().stream()
                .parallel()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(", "))
                 : "";
    }


    public String generateToken(
            Map<String, ?> claims,
            UserDetails user
    ) {

        return buildToken(claims, user, false);
    }


    public String generateToken(
            UserDetails user
    ) {
        Map<String, String> claim = new HashMap<>();

        claim.put("scope", buildUserScopeClaim(user) );
        return buildToken(claim, user,false);
    }

    public String generateRefreshToken(
            UserDetails user
    ) {
        Map<String, Boolean> claim = new HashMap<>();

        claim.put("refresh", true);
        return  buildToken(claim, user, true);
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        return getClaim(token, Claims::getExpiration).after(new Date());
    }

    public Boolean hasRefreshClaim(String token) {

        return  getAllClaims(token).get("refresh", Boolean.class);
    }



}
