package org.rolandnii.jwt_auth.service;


import lombok.RequiredArgsConstructor;
import org.rolandnii.jwt_auth.dto.UserDto;
import org.rolandnii.jwt_auth.exceptions.UserAuthException;
import org.rolandnii.jwt_auth.exceptions.response.ApiResponse;
import org.rolandnii.jwt_auth.model.Role;
import org.rolandnii.jwt_auth.model.User;
import org.rolandnii.jwt_auth.repository.UserRespository;
import org.rolandnii.jwt_auth.requests.LoginRequest;
import org.rolandnii.jwt_auth.requests.RegisterUserRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final JwtService tokenService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager manager;
    private final UserRespository userRespository;


    public ApiResponse register(RegisterUserRequest request) {

        var userData = userRespository.findByUsername(request.username()).orElse(null);
        if (userData != null) {
            Map<String, String[]> errorData = new HashMap<>();
            errorData.put("username", new String[]{"username already in use"});
            throw new UserAuthException("something went wrong", errorData);
        }
        User user = User.builder()
                .username(request.username())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();
      var newUser =   userRespository.save(user);

        return ApiResponse.builder()
                .statusCode(200)
                .message("login successful")
                .data(buildSuccessResponseData(newUser))
                .build();

    }

    public ApiResponse login(LoginRequest loginRequest) {
        var user = userRespository.findByUsername(loginRequest.username()).orElse(null);
        if (Objects.isNull(user)) throw new UserAuthException("wrong login credentials");

        Authentication authUser = manager.authenticate(new UsernamePasswordAuthenticationToken(user, loginRequest.password(), user.getAuthorities()));
        if (!authUser.isAuthenticated()) throw new UserAuthException("wrong login credentials");


        return ApiResponse.builder()
                .statusCode(200)
                .message("login successful")
                .data(buildSuccessResponseData((User) authUser.getPrincipal()))
                .build();
    }

    public ApiResponse newAccessToken(UserDetails user) {

        var map = mapInstance();
        String token = tokenService.generateToken(user);
        map.put("accessToken", token);
        return ApiResponse.builder()
                .statusCode(200)
                .message("login successful")
                .data(map)
                .build();
    }


    private Map<String , Object>  mapInstance() {
        return new HashMap<>();
    }
    private Map<String, Object> buildSuccessResponseData(User user) {
        var map = mapInstance();
        map.put("user", UserDto.mapUserToDto(user));
        map.put("access_token", tokenService.generateToken(user));
        map.put("refresh_token", tokenService.generateRefreshToken(user));

        return map;
    }
}
