package com.beat_code.demo.service.impl;

import com.beat_code.demo.repository.PasswordResetTokenRepository;
import com.beat_code.demo.repository.VerificationTokenRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TokenCleanupSchedulerImpl {

    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final VerificationTokenRepository verificationTokenRepository;

    @Scheduled(fixedRate = 900000)
    @Transactional
    public void cleanExpiredTokens() {

        LocalDateTime now = LocalDateTime.now();

        passwordResetTokenRepository.deleteByExpiryDateBefore(now);
        verificationTokenRepository.deleteByExpiryDateBefore(now);

        System.out.println("Expired tokens cleaned at: " + LocalDateTime.now());
    }
    
}
