package org.rolandnii.jwt_auth.config;

import lombok.RequiredArgsConstructor;
import org.rolandnii.jwt_auth.app.AuthEntryPoint;
import org.rolandnii.jwt_auth.app.JwtFilter;
import org.rolandnii.jwt_auth.repository.UserRespository;
import org.rolandnii.jwt_auth.service.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.LogoutFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private static final String[] PUBLIC_URIS = {
            "/auth/login",
            "/auth/register"
    };
    private final JwtService jwtService;
    private final UserRespository userRespository;

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(request ->

                        request.requestMatchers(PUBLIC_URIS).permitAll()
                                .anyRequest().authenticated())
                .csrf(AbstractHttpConfigurer::disable).
                authenticationProvider(authenticationProvider())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(x -> x.authenticationEntryPoint(
                        new AuthEntryPoint()
                ))
                .addFilterAfter(jwtFilter(), LogoutFilter.class)
        ;

        return http.build();
    }

    @Bean
    UserDetailsService userDetailsService() {

        return username -> userRespository.findByUsername(username).orElse(null)
        ;
    }

    @Bean
    PasswordEncoder passwordEncoder() {

        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }


    @Bean
    AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService());
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

//    @Bean
//    FilterRegistrationBean<JwtFilter> jwtFilterFilterRegistrationBean() {
//        FilterRegistrationBean<JwtFilter> filterBean = new FilterRegistrationBean<>(jwtFilter());
//
//        filterBean.setEnabled(false);
//        return filterBean;
//    }

    @Bean
    JwtFilter jwtFilter() {
        return new JwtFilter(jwtService, userDetailsService());
    }


//
//    @Bean
//    public JwtDecoder jwtDecoder() {
//
//        return NimbusJwtDecoder.withSecretKey(appProps.getKey()).macAlgorithm(MacAlgorithm.HS256).build();
//    }
//
//
//    @Bean
//     public JwtEncoder jwtEncoder() {
//
//        return new NimbusJwtEncoder( new ImmutableSecret<>(appProps.getKey()));
//    }


//    static class CustomAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {
//        public AbstractAuthenticationToken convert(@NonNull Jwt jwt) {
//            return new CustomAuthConverter(jwt);
//        }
//    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration e) throws Exception {

        return e.getAuthenticationManager();
    }


    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowCredentials(true);
        configuration.setAllowedOrigins(List.of("*"));
        configuration.setAllowedMethods(List.of("PUT", "POST", "GET"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration(
                "/**", configuration);

        return source;

    }


}

