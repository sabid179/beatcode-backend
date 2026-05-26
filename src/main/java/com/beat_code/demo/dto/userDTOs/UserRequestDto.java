package com.beat_code.demo.dto.userDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDto {

    private Long id;

    private String name;

    private String handle;

    private String email;

    private String passwordHash;

    private Long accountStatusId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
