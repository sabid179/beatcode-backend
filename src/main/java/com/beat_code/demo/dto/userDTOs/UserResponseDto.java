package com.beat_code.demo.dto.userDTOs;

import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.AccountStatus;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserResponseDto {

    private Long id;

    private String name;
    private String handle;
    private String email;

    private AccountStatus accountStatus;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static UserResponseDto fromUser (User user) {
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.id = user.getId();
        responseDto.name = user.getName();
        responseDto.handle = user.getHandle();
        responseDto.email = user.getEmail();
        responseDto.accountStatus = user.getAccountStatus();
        responseDto.createdAt = user.getCreatedAt();
        responseDto.updatedAt = user.getUpdatedAt();
        return responseDto;
    }
}
