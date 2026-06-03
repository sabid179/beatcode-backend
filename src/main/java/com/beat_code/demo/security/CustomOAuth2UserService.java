package com.beat_code.demo.security;

import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.AccountStatus;
import com.beat_code.demo.model.enums.AuthProvider;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.JwtService;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request)
            throws OAuth2AuthenticationException {

        OAuth2User oauthUser = super.loadUser(request);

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
                    .build();

            user = userRepository.save(user);
        }

        String token = jwtService.generateToken(user.getEmail());

        Map<String, Object> attributes = new HashMap<>(oauthUser.getAttributes());
        attributes.put("token", token);
        attributes.put("userId", user.getId());

        return new DefaultOAuth2User(
                List.of(new SimpleGrantedAuthority("ROLE_GENERAL")),
                attributes,
                "email"
        );
    }

}