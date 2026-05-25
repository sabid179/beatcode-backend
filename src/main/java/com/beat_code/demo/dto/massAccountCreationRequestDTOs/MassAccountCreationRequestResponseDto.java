package com.beat_code.demo.dto.massAccountCreationRequestDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;

import com.beat_code.demo.model.MassAccountCreationRequest;

import com.beat_code.demo.model.enums.RequestStatus;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class MassAccountCreationRequestResponseDto {

    private Long id;

    private ContestResponseDto contest;

    private Integer requiredAccounts;

    private String csv;
    private String requestLetter;

    private LocalDateTime requestDateTime;

    private RequestStatus requestStatus;

    public static MassAccountCreationRequestResponseDto fromMassAccountCreationRequest(MassAccountCreationRequest massAccountCreationRequest) {
        MassAccountCreationRequestResponseDto responseDto = new MassAccountCreationRequestResponseDto();
        responseDto.id = massAccountCreationRequest.getId();;
        responseDto.contest = massAccountCreationRequest.getContest() != null?
                ContestResponseDto.fromContest(massAccountCreationRequest.getContest())
        : null;
        responseDto.requiredAccounts = massAccountCreationRequest.getRequiredAccounts();
        responseDto.csv = massAccountCreationRequest.getCsv();
        responseDto.requestLetter = massAccountCreationRequest.getRequestLetter();;
        responseDto.requestDateTime = massAccountCreationRequest.getRequestDateTime();
        responseDto.requestStatus = massAccountCreationRequest.getRequestStatus();
        return responseDto;
    }
}
