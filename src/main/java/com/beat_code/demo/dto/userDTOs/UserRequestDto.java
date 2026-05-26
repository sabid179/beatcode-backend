package com.beat_code.demo.dto.userDTOs;

import com.beat_code.demo.model.enums.AccountStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDto {

    private String name;
    private String handle;
    private String email;
    private String passwordHash;
    private AccountStatus accountStatus;
}
