package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.userDTOs.UserRequestDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.User;

import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponseDto::fromUser)
                .toList();
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return UserResponseDto.fromUser(user);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (userRequestDto.getName() != null) {
            user.setName(userRequestDto.getName());
        }

        if (userRequestDto.getHandle() != null) {
            user.setHandle(userRequestDto.getHandle());
        }

        if (userRequestDto.getEmail() != null) {
            user.setEmail(userRequestDto.getEmail());
        }

        if (userRequestDto.getPasswordHash() != null) {
            user.setPasswordHash(userRequestDto.getPasswordHash());
        }

        if (userRequestDto.getAccountStatus() != null) {
            user.setAccountStatus(userRequestDto.getAccountStatus());
        }

        User updatedUser = userRepository.save(user);
        return UserResponseDto.fromUser(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public Long countUsers() {
        return userRepository.count();
    }
}
