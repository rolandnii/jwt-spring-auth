package org.rolandnii.jwt_auth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtService jwtService;
//    public JwtEncoder encoder;
//
//    public TokenService(JwtEncoder jwtEncoder) {
//        this.encoder = jwtEncoder;
//    }
//
//    public String generateToken(String username) {
//
//        Instant now = Instant.now();
//        JwtClaimsSet claimsSet = JwtClaimsSet.builder()
//                .issuer("self")
//                .issuedAt(now)
//                .expiresAt(now.plus(12, ChronoUnit.HOURS))
//                .subject(username)
//                .claim("scope", "file:read file:write file:destroy")
//                .build();1
//
//        return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claimsSet)).getTokenValue();
//    }



    public String generateToken(UserDetails user) {
        return jwtService.generateToken(user);
    }
}
