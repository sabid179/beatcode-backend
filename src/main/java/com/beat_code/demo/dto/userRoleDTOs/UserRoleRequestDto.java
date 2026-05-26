package com.beat_code.demo.dto.userRoleDTOs;

import com.beat_code.demo.model.UserRole;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRoleRequestDto {

    private Long userId;
    private UserRole role;
}
