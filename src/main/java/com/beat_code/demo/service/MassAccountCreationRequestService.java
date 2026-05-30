package com.beat_code.demo.service;

import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestRequestDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestResponseDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestStatusUpdateRequestDto;

import java.util.List;

public interface MassAccountCreationRequestService {

    MassAccountCreationRequestResponseDto createRequest(
            MassAccountCreationRequestRequestDto requestDto
    );

    MassAccountCreationRequestResponseDto getRequest(
            Long id
    );

    List<MassAccountCreationRequestResponseDto> allRequests();

    MassAccountCreationRequestResponseDto updateRequestStatus(
            Long id,
            MassAccountCreationRequestStatusUpdateRequestDto requestDto
    );

    void cancelRequest(Long id);

    MassAccountCreationRequestResponseDto requestForAContest(
            Long contestId
    );

}
