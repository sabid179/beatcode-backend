package com.beat_code.demo.service;

import com.beat_code.demo.model.PasswordResetToken;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.VerificationToken;

public interface TokenService {

    VerificationToken createVerificationToken(User user);

    VerificationToken validateVerificationToken(String token);

    PasswordResetToken createPasswordResetToken(User user);

    PasswordResetToken validatePasswordResetToken(String token);
}
