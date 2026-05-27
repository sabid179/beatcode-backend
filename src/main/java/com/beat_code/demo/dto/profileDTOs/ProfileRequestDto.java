package com.beat_code.demo.dto.profileDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileRequestDto {

    private String avatarUrl;
    private String bio;
    private String institution;
    private String city;
    private String country;
}
