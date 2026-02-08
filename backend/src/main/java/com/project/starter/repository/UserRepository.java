package com.project.starter.repository;

import com.project.starter.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

// Repository for managing User data in database
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Find User by email
    Optional<User> findByEmail(String email);
    
    // Check if email exists in system
    boolean existsByEmail(String email);
}
