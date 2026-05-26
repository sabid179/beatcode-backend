package com.beat_code.demo.dto.profileDTOs;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileRequestDto {

    private Long id;

    private Long userId;

    private String avatarUrl;
    private String bio;
    private String institution;
    private String city;
    private String country;

    private Integer solvePoints;
    private Integer contributionPoints;

    private LocalDateTime lastUpdatedAt;
}
