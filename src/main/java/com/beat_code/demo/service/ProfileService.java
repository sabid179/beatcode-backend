package com.beat_code.demo.service;

import com.beat_code.demo.dto.profileDTOs.ProfileRequestDto;
import com.beat_code.demo.dto.profileDTOs.ProfileResponseDto;

public interface ProfileService {

    ProfileResponseDto getProfile(Long userId);

    ProfileResponseDto updateProfile(Long userId, ProfileRequestDto profileRequestDto);
}
