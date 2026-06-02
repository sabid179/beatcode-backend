package com.beat_code.demo.repository;

import com.beat_code.demo.model.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {

    PasswordResetToken findByToken(String token);

    boolean existsByToken(String token);

    void deleteByExpiryDateBefore(LocalDateTime time);
}
