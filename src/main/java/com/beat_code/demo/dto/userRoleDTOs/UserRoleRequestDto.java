package com.beat_code.demo.dto.userRoleDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRoleRequestDto {

    private Long id;

    private Long userId;

    private Long roleId;

    private LocalDateTime lastRoleAssignment;
}
