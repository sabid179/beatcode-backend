package com.beat_code.demo.security;

import com.beat_code.demo.model.User;

import com.beat_code.demo.model.enums.AccountStatus;
import com.beat_code.demo.model.enums.RoleType;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@RequiredArgsConstructor
public class UserPrincipal implements UserDetails {

    @Getter
    private final User user;
    private final RoleType role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        String roleStr = "ROLE_" + (role != null ? role.name() : "GENERAL");
        return Collections.singleton(
                new SimpleGrantedAuthority(roleStr)
        );
    }

    @Override
    public String getPassword() {
        return user.getPasswordHash();
    }

    @Override
    public String getUsername() {
        return user.getHandle();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return user.getAccountStatus() == AccountStatus.ACTIVE;
    }

}
