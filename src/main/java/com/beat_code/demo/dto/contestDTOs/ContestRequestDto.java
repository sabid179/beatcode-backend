package com.beat_code.demo.dto.contestDTOs;

import com.beat_code.demo.model.enums.ContestMode;
import com.beat_code.demo.model.enums.HostingStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContestRequestDto {

    private Long hostId;
    private String contestTitle;

    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    private ContestMode contestMode;
    private HostingStatus hostingStatus;
}
