package com.beat_code.demo.service;

import com.beat_code.demo.dto.authDTOs.ChangePasswordRequestDto;
import com.beat_code.demo.dto.authDTOs.ForgotPasswordRequestDto;
import com.beat_code.demo.dto.authDTOs.LoginRequestDto;
import com.beat_code.demo.dto.authDTOs.ResetPasswordRequestDto;

import com.beat_code.demo.dto.userDTOs.UserRequestDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

public interface AuthService {

    UserResponseDto register(UserRequestDto userRequestDto);

    UserResponseDto login(LoginRequestDto loginRequestDto);

    UserResponseDto getCurrentUser();

    void forgotPassword(ForgotPasswordRequestDto requestDto);

    void resetPassword(ResetPasswordRequestDto requestDto);

    void changePassword(ChangePasswordRequestDto requestDto);

    void activateAccount(String token);
}
