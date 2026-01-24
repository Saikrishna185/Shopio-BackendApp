package com.sk.app.shopiobackendapp.users.repository;

import com.sk.app.shopiobackendapp.users.entity.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String email);
    Optional<Users> findByUsername(String username);
    @Modifying
    @Transactional
    @Query("""
    DELETE FROM Users u
    WHERE u.emailVerified = false
      AND u.createdAt < :threshold
""")
    void deleteUnverifiedUsers(LocalDateTime threshold);
    
}
