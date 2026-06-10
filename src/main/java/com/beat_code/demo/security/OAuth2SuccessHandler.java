package com.beat_code.demo.security;

import com.beat_code.demo.model.Profile;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.AccountStatus;
import com.beat_code.demo.model.enums.AuthProvider;
import com.beat_code.demo.repository.ProfileRepository;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final JwtService jwtService;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException {

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();
        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");

        User user = userRepository.findByEmail(email);

        if (user == null) {
            user = User.builder()
                    .email(email)
                    .name(name)
                    .handle(email.split("@")[0])
                    .authProvider(AuthProvider.GOOGLE)
                    .accountStatus(AccountStatus.ACTIVE)
                    .passwordHash("")
                    .build();
            user = userRepository.save(user);
        }

        if (!profileRepository.existsByUser_Id(user.getId())) {
            Profile profile = Profile.builder()
                    .user(user)
                    .solvePoints(0)
                    .contributionPoints(0)
                    .bio("")
                    .institution("")
                    .city("")
                    .country("")
                    .avatarUrl("https://ui-avatars.com/api/?name=" + name.replace(" ", "+") + "&background=6366f1&color=fff&size=200")
                    .build();
            profileRepository.save(profile);
        }

        String token = jwtService.generateToken(user.getEmail());

        response.sendRedirect(
                frontendUrl + "/oauth-success?token=" + token + "&userId=" + user.getId()
        );
    }
}