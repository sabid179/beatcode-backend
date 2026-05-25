package com.beat_code.demo.dto.userRoleDTOs;

import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.UserRole;

import com.beat_code.demo.model.enums.RoleType;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserRoleResponseDto {
    private Long id;

    private UserResponseDto user;
    private RoleType role;

    private LocalDateTime lastRoleAssignment;

    public static UserRoleResponseDto fromUserRole(UserRole userRole) {
        UserRoleResponseDto responseDto = new UserRoleResponseDto();
        responseDto.id = userRole.getId();
        responseDto.user = userRole.getUser() != null?
                UserResponseDto.fromUser(userRole.getUser())
        : null;
        responseDto.role = userRole.getRole();
        responseDto.lastRoleAssignment = userRole.getLastRoleAssignment();
        return responseDto;
    }
}
