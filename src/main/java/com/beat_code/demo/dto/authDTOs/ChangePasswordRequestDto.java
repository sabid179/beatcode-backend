package com.beat_code.demo.dto.authDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChangePasswordRequestDto {

    private Long userId;
    private String oldPassword;
    private String newPassword;
}
