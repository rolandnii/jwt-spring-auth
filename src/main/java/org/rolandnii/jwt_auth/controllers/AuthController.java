package org.rolandnii.jwt_auth.controllers;

import lombok.RequiredArgsConstructor;
import org.rolandnii.jwt_auth.exceptions.response.ApiResponse;
import org.rolandnii.jwt_auth.requests.LoginRequest;
import org.rolandnii.jwt_auth.requests.RegisterUserRequest;
import org.rolandnii.jwt_auth.service.AuthService;
import org.rolandnii.jwt_auth.service.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final TokenService tokenService;
    private final AuthService authService;


    @PostMapping("/login")
    public @ResponseBody ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/register")
    public @ResponseBody ResponseEntity<?> register(@RequestBody RegisterUserRequest registerUserRequest) {

        return ResponseEntity.ok(authService.register(registerUserRequest));
    }

    @GetMapping("/refresh/token")
    public @ResponseBody  ResponseEntity<?> generateNewAccessToken(Authentication authentication) {
        var user = (UserDetails) authentication.getPrincipal();

        return ResponseEntity.ok(ApiResponse.builder().data(tokenService.generateToken(user)));
    }
}

