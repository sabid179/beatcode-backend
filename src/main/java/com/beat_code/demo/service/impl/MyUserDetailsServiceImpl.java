package com.beat_code.demo.service.impl;

import com.beat_code.demo.model.User;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.security.UserPrincipal;

import com.beat_code.demo.service.UserRoleService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private final UserRoleService userRoleService;

    @Override
    public UserDetails loadUserByUsername(String userIdStr) {

        Long userId = Long.parseLong(userIdStr);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new UserPrincipal(
                user,
                userRoleService.getUserRole(user.getId()).getRole()
        );
    }

}
