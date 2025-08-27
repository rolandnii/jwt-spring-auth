package org.rolandnii.jwt_auth.dto;

import lombok.*;
import org.rolandnii.jwt_auth.model.Role;
import org.rolandnii.jwt_auth.model.User;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private Role role;


    public static UserDto mapUserToDto(User user) {

        return builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .role(user.getRole())
                .username(user.getUsername())
                .build();
    }

}
