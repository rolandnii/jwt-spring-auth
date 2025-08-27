package org.rolandnii.jwt_auth.repository;

import org.rolandnii.jwt_auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRespository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}
