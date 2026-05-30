package com.beat_code.demo.service;

import com.beat_code.demo.dto.userRoleDTOs.UserRoleResponseDto;

public interface UserRoleService {

    UserRoleResponseDto makeAdmin(Long userId);

    UserRoleResponseDto makeGeneralUser(Long userId);

    UserRoleResponseDto getUserRole(Long userId);
}
