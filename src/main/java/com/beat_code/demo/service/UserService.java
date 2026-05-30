package com.beat_code.demo.service;

import com.beat_code.demo.dto.userDTOs.UserRequestDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import java.util.List;

public interface UserService {

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserById(Long id);

    UserResponseDto updateUser(Long id, UserRequestDto userRequestDto);

    void deleteUser(Long id);

    Long countUsers();
}
