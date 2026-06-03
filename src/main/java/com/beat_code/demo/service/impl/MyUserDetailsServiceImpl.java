package com.beat_code.demo.service.impl;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;
import com.beat_code.demo.model.User;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.security.UserPrincipal;

import com.beat_code.demo.service.UserRoleService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private final UserRoleService userRoleService;

    @Override
    public UserDetails loadUserByUsername(String email) {

        if (!userRepository.existsByEmail(email)) {
            throw new UserNotFoundException(email, true);
        }

        User user = userRepository.findByEmail(email);

        return new UserPrincipal(
                user,
                userRoleService.getUserRole(user.getId()).getRole()
        );
    }

}
