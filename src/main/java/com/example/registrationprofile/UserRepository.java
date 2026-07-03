package com.example.registrationprofile;

/**
 * Migrated to Java 17 by Java Migration Accelerator
 * Original location: UserRepository.java
 * Package: com.example.registrationprofile
 */


import com.example.registrationprofile.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
