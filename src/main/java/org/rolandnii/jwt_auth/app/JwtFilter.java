package org.rolandnii.jwt_auth.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.rolandnii.jwt_auth.exceptions.response.ErrorResponse;
import org.rolandnii.jwt_auth.service.JwtService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;
import java.util.logging.Logger;

public class JwtFilter extends OncePerRequestFilter {

    private  final static String REFRESH_TOKEN_URI = "/auth/refresh/token";
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final Logger logger = Logger.getLogger(getClass().getName());


    public JwtFilter(JwtService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

       try {
           SecurityContext context = SecurityContextHolder.getContext();
           String authValue = request.getHeader(HttpHeaders.AUTHORIZATION);


           if (context.getAuthentication() != null || authValue == null || !authValue.startsWith("Bearer")) {
               filterChain.doFilter(request, response);
               return;
           }



           String token = authValue.substring(7);
           String username = jwtService.getUsername(token);
           UserDetails user = userDetailsService.loadUserByUsername(username);

           if (Objects.nonNull(user) &&  jwtService.validateToken(token, user)) {


               Boolean hasClaim  = jwtService.hasRefreshClaim(token);
               String  requestUri = request.getRequestURI();

               if ( checkRefreshURIAccess(hasClaim, requestUri) || checkAccessTokenURIAccess(hasClaim, requestUri)) {
                   filterChain.doFilter(request, response);


                   return;
               }

               UsernamePasswordAuthenticationToken authUser = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
               authUser.setDetails(
                       new WebAuthenticationDetailsSource().buildDetails(request)
               );
               SecurityContextHolder.getContext().setAuthentication(authUser);



           }

           filterChain.doFilter(request, response);

       }
       catch (JwtException e) {

           ObjectMapper mapper = new ObjectMapper();
           var errorResponse = ErrorResponse.newInstance()
                   .setMessage("unauthenticated user request")
                   .setStatusCode(HttpStatus.UNAUTHORIZED.value())
                   .setErrors(null);
           response.setStatus(HttpStatus.UNAUTHORIZED.value());
           response.setContentType(MediaType.APPLICATION_JSON_VALUE);
           response.getWriter().write(mapper.writeValueAsString(errorResponse));
       }

    }

    private boolean checkRefreshURIAccess(Boolean hasClaim, String requestUri) {

        return  Objects.nonNull(hasClaim) && !requestUri.equalsIgnoreCase(REFRESH_TOKEN_URI);
    }

    private boolean checkAccessTokenURIAccess(Boolean hasClaim, String requestUri) {

        return  Objects.isNull(hasClaim) && requestUri.equalsIgnoreCase(REFRESH_TOKEN_URI);
    }


}
