package com.beat_code.demo.service.impl;

import com.beat_code.demo.model.PasswordResetToken;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.VerificationToken;
import com.beat_code.demo.repository.PasswordResetTokenRepository;
import com.beat_code.demo.repository.VerificationTokenRepository;
import com.beat_code.demo.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private final VerificationTokenRepository verificationTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;

    @Override
    public VerificationToken createVerificationToken(User user) {

        VerificationToken vt = new VerificationToken();
        vt.setToken(UUID.randomUUID().toString());
        vt.setUser(user);
        vt.setExpiryDate(LocalDateTime.now().plusMinutes(30));

        return verificationTokenRepository.save(vt);
    }

    @Override
    public VerificationToken validateVerificationToken(String token) {

        if (!verificationTokenRepository.existsByToken(token)) {
            throw new RuntimeException("Invalid Token!");
        }

        VerificationToken vt = verificationTokenRepository.findByToken(token);

        if (vt.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expired");
        }

        return vt;
    }

    @Override
    public PasswordResetToken createPasswordResetToken(User user) {

        PasswordResetToken prt = new PasswordResetToken();
        prt.setToken(UUID.randomUUID().toString());
        prt.setUser(user);
        prt.setExpiryDate(LocalDateTime.now().plusMinutes(15));

        return passwordResetTokenRepository.save(prt);
    }

    @Override
    public PasswordResetToken validatePasswordResetToken(String token) {

        if (!passwordResetTokenRepository.existsByToken(token)) {
            throw new RuntimeException("Invalid Token!");
        }

        PasswordResetToken prt = passwordResetTokenRepository.findByToken(token);

        if (prt.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expired");
        }

        return prt;
    }

}
