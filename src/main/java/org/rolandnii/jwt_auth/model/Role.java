package org.rolandnii.jwt_auth.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.rolandnii.jwt_auth.model.Permission.*;

@RequiredArgsConstructor
public enum Role {
   USER(
           Collections.emptySet()
   ),
    ADMIN(Set.of(
            ADMINREAD,
            ADMINWRITE
    ));

   @Getter
   private final Collection<Permission> permissions;

   public Collection<? extends GrantedAuthority> getAuthorities() {
       List<SimpleGrantedAuthority> authorities = this.permissions.stream()
               .parallel()
               .map(permission -> new SimpleGrantedAuthority(permission.getValue()))
               .collect(Collectors.toList());
       authorities.add(new SimpleGrantedAuthority("ROLE_"+ this.name()));

       return authorities;
   }

    public String getAuthoritiesAsString() {
       String authorities = this.permissions.stream()
               .parallel()
               .map(Permission::getValue)
               .collect(Collectors.joining(", "));
      return authorities.concat(", ROLE_"+ this.name()) ;

   }
}
