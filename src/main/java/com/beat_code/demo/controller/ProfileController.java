package com.beat_code.demo.controller;

import com.beat_code.demo.dto.profileDTOs.ProfileRequestDto;
import com.beat_code.demo.dto.profileDTOs.ProfileResponseDto;
import com.beat_code.demo.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ProfileResponseDto> getProfile(
            @PathVariable Long userId) {
        ProfileResponseDto profileResponseDto = profileService.getProfile(userId);
        return ResponseEntity.ok(profileResponseDto);
    }


    @PatchMapping("/{userId}")
    public ResponseEntity<ProfileResponseDto> updateProfile(
            @PathVariable Long userId,
            @RequestBody ProfileRequestDto profileRequestDto
    ) {
        ProfileResponseDto updatedProfileDto = profileService.updateProfile(userId, profileRequestDto);
        return ResponseEntity.ok(updatedProfileDto);
    }

}
