package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.authDTOs.ChangePasswordRequestDto;
import com.beat_code.demo.dto.authDTOs.ForgotPasswordRequestDto;
import com.beat_code.demo.dto.authDTOs.LoginRequestDto;
import com.beat_code.demo.dto.authDTOs.ResetPasswordRequestDto;

import com.beat_code.demo.dto.userDTOs.UserRequestDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Profile;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.PasswordResetToken;
import com.beat_code.demo.model.VerificationToken;

import com.beat_code.demo.model.enums.AccountStatus;
import com.beat_code.demo.model.enums.AuthProvider;

import com.beat_code.demo.repository.PasswordResetTokenRepository;
import com.beat_code.demo.repository.ProfileRepository;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.repository.VerificationTokenRepository;

import com.beat_code.demo.security.UserPrincipal;
import com.beat_code.demo.service.AuthService;
import com.beat_code.demo.service.EmailService;
import com.beat_code.demo.service.JwtService;
import com.beat_code.demo.service.TokenService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final VerificationTokenRepository verificationTokenRepository;
    private final ProfileRepository profileRepository;

    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final TokenService tokenService;
    private final EmailService emailService;

    private final AuthenticationManager authenticationManager;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Override
    public UserResponseDto register(UserRequestDto dto) {

        if (userRepository.existsByHandle(dto.getHandle())) {
            throw new RuntimeException("Handle already exists");
        }

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .name(dto.getName())
                .handle(dto.getHandle())
                .email(dto.getEmail())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                .authProvider(AuthProvider.LOCAL)
                .accountStatus(AccountStatus.INACTIVE)
                .build();

        User savedUser = userRepository.save(user);

        Profile profile = Profile.builder()
                .user(user)
                .bio("")
                .city("")
                .country("")
                .contributionPoints(0)
                .solvePoints(0)
                .institution("").build();

        profileRepository.save(profile);

        VerificationToken token =
                tokenService.createVerificationToken(savedUser);

        String link = frontendUrl + "/activate-account?token="
                + token.getToken();

        emailService.send(
                savedUser.getEmail(),
                "Activate Account",
                link
        );

        return UserResponseDto.fromUser(savedUser);
    }

    @Override
    public UserResponseDto login(LoginRequestDto dto) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.getEmail(),
                                dto.getPassword()
                        )
                );

        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        User user = principal.getUser();

        String token = jwtService.generateToken(user.getEmail());

        return UserResponseDto.fromUserWithToken(user, token);
    }

    @Override
    public UserResponseDto getCurrentUser() {
        return UserResponseDto.fromUser(getUser());
    }

    @Override
    public void forgotPassword(ForgotPasswordRequestDto dto) {
        if (!userRepository.existsByEmail(dto.getEmail())) {
            throw new UserNotFoundException(dto.getEmail(), true);
        }

        User user = userRepository.findByEmail(dto.getEmail());

        PasswordResetToken token =
                tokenService.createPasswordResetToken(user);

        String link = frontendUrl + "/reset-password?token="
                + token.getToken();

        emailService.send(
                user.getEmail(),
                "Reset Password",
                link
        );
    }

    @Override
    public void resetPassword(
            ResetPasswordRequestDto requestDto
    ) {

        PasswordResetToken prt =
                tokenService.validatePasswordResetToken(requestDto.getToken());

        User user = prt.getUser();

        user.setPasswordHash(
                passwordEncoder.encode(requestDto.getNewPassword())
        );

        userRepository.save(user);
        passwordResetTokenRepository.delete(prt);
    }

    @Override
    public void changePassword(ChangePasswordRequestDto requestDto) {

        User user = getUser();

        if (!passwordEncoder.matches(
                requestDto.getOldPassword(),
                user.getPasswordHash()
        )) {
            throw new RuntimeException("Incorrect password");
        }

        user.setPasswordHash(
                passwordEncoder.encode(requestDto.getNewPassword())
        );

        userRepository.save(user);
    }

    @Override
    public void activateAccount(String token) {

        VerificationToken vt =
                tokenService.validateVerificationToken(token);

        User user = vt.getUser();

        user.setAccountStatus(AccountStatus.ACTIVE);

        userRepository.save(user);

        verificationTokenRepository.delete(vt);
    }

    private User getUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null) throw new RuntimeException("Unauthenticated");

        UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
        String email = principal.getUser().getEmail();

        if (userRepository.existsByEmail(email)) {
            return userRepository.findByEmail(email);
        } else {
            throw new UserNotFoundException(email, true);
        }
    }

}
