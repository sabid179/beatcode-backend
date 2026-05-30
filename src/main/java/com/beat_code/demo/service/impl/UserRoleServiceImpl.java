package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.userRoleDTOs.UserRoleResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.User;
import com.beat_code.demo.model.UserRole;
import com.beat_code.demo.model.enums.RoleType;

import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.repository.UserRoleRepository;

import com.beat_code.demo.service.UserRoleService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRoleRepository userRoleRepository;
    private final UserRepository userRepository;

    @Override
    public UserRoleResponseDto makeAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new UserNotFoundException(userId)
                );

        UserRole userRole = null;
        if (userRoleRepository.existsByUser_Id(userId)) {
            userRole = userRoleRepository.findByUser_Id(userId);
        }

        if (userRole == null) {
            userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(RoleType.ADMIN);

            UserRole savedUserRole = userRoleRepository.save(userRole);
            return UserRoleResponseDto.fromUserRole(savedUserRole);
        } else {
            if (userRole.getRole() != RoleType.ADMIN) {
                userRole.setRole(RoleType.ADMIN);

                UserRole savedUserRole = userRoleRepository.save(userRole);
                return UserRoleResponseDto.fromUserRole(savedUserRole);
            }
            return  UserRoleResponseDto.fromUserRole(userRole);
        }
    }

    @Override
    public UserRoleResponseDto makeGeneralUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new UserNotFoundException(userId)
                );

        UserRole userRole = null;
        if (userRoleRepository.existsByUser_Id(userId)) {
            userRole = userRoleRepository.findByUser_Id(userId);
        }

        if (userRole == null) {
            userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(RoleType.GENERAL);

            UserRole savedUserRole = userRoleRepository.save(userRole);
            return UserRoleResponseDto.fromUserRole(savedUserRole);
        } else {
            if (userRole.getRole() != RoleType.GENERAL) {
                userRole.setRole(RoleType.GENERAL);

                UserRole savedUserRole = userRoleRepository.save(userRole);
                return UserRoleResponseDto.fromUserRole(savedUserRole);
            }
            return  UserRoleResponseDto.fromUserRole(userRole);
        }
    }

    @Override
    public UserRoleResponseDto getUserRole(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new UserNotFoundException(userId)
                );

        UserRole userRole = null;
        if (userRoleRepository.existsByUser_Id(userId)) {
            userRole = userRoleRepository.findByUser_Id(userId);
        }

        if (userRole == null) {
            userRole = new UserRole();
            userRole.setUser(user);
            userRole.setRole(RoleType.GENERAL);

            UserRole savedUserRole = userRoleRepository.save(userRole);
            return UserRoleResponseDto.fromUserRole(savedUserRole);
        } else {
            return  UserRoleResponseDto.fromUserRole(userRole);
        }
    }

}
