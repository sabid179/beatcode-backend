package com.beat_code.demo.dto.authDTOs;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResetPasswordRequestDto {

    private String token;
    private String newPassword;
}
