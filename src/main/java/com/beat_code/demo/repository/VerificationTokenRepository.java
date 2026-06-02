package com.beat_code.demo.repository;

import com.beat_code.demo.model.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {

    VerificationToken findByToken(String token);

    boolean existsByToken(String token);

    void deleteByExpiryDateBefore(LocalDateTime time);

}
