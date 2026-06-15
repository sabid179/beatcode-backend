package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.profileDTOs.ProfileRequestDto;
import com.beat_code.demo.dto.profileDTOs.ProfileResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProfileNotFoundException;

import com.beat_code.demo.model.Profile;

import com.beat_code.demo.repository.ProfileRepository;

import com.beat_code.demo.service.ProfileService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;

    @Override
    public ProfileResponseDto getProfile(Long userId) {
        if (!profileRepository.existsByUser_Id(userId)) {
            throw new ProfileNotFoundException(userId);
        }

        Profile profile = profileRepository.findByUser_Id(userId);
        return ProfileResponseDto.fromProfile(profile);
    }

    @Override
    public ProfileResponseDto updateProfile(Long userId, ProfileRequestDto profileRequestDto) {
        if (!profileRepository.existsByUser_Id(userId)) {
            throw new ProfileNotFoundException(userId);
        }

        Profile profile = profileRepository.findByUser_Id(userId);

        if (profileRequestDto.getAvatarUrl() != null) {
            profile.setAvatarUrl(profileRequestDto.getAvatarUrl());
        }

        if (profileRequestDto.getBio() != null) {
            profile.setBio(profileRequestDto.getBio());
        }

        if (profileRequestDto.getInstitution() != null) {
            profile.setInstitution(profileRequestDto.getInstitution());
        }

        if (profileRequestDto.getCity() != null) {
            profile.setCity(profileRequestDto.getCity());
        }

        if (profileRequestDto.getCountry() != null) {
            profile.setCountry(profileRequestDto.getCountry());
        }

        Profile updatedProfile = profileRepository.save(profile);

        return ProfileResponseDto.fromProfile(updatedProfile);
    }
}
