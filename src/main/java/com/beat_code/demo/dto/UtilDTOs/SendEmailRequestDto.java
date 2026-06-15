package com.beat_code.demo.dto.UtilDTOs;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SendEmailRequestDto {
    private String name;
    private String email;
    private String message;
}
