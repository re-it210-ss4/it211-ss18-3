package com.it211_ss18_03.repository;

import java.util.Optional;

import com.it211_ss18_03.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}