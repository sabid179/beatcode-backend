package com.beat_code.demo.dto.profileDTOs;

import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Profile;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProfileResponseDto {

    private Long id;

    private UserResponseDto user;

    private String avatarUrl;
    private String bio;
    private String institution;
    private String city;
    private String country;

    private Integer solvePoints;
    private Integer contributionPoints;

    private LocalDateTime lastUpdatedAt;

    public static ProfileResponseDto fromProfile(Profile profile) {
        ProfileResponseDto responseDto = new ProfileResponseDto();
        responseDto.id = profile.getId();
        responseDto.user = profile.getUser() != null?
                UserResponseDto.fromUser(profile.getUser())
        : null;
        responseDto.avatarUrl = profile.getAvatarUrl();
        responseDto.bio = profile.getBio();
        responseDto.institution = profile.getInstitution();
        responseDto.city = profile.getCity();
        responseDto.country = profile.getCountry();
        responseDto.solvePoints = profile.getSolvePoints();
        responseDto.contributionPoints = profile.getContributionPoints();
        responseDto.lastUpdatedAt = profile.getLastUpdatedAt();
        return responseDto;
    }
}
