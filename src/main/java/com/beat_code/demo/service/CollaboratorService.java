package com.beat_code.demo.service;

import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorRequestDto;
import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorResponseDto;
import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorUpdateStatusRequestDto;

import com.beat_code.demo.model.enums.ResourceType;

import java.util.List;

public interface CollaboratorService {

    CollaboratorResponseDto addCollaborator(
            CollaboratorRequestDto collaboratorDto
    );

    List<CollaboratorResponseDto> getAllCollaborators(
            ResourceType resourceType,
            Long problemId,
            Long contestId
    );

    CollaboratorResponseDto updateStatus(
            Long id,
            CollaboratorUpdateStatusRequestDto collaboratorUpdateStatusRequestDto
    );

    List<CollaboratorResponseDto> problemCollaborators(Long problemId);

    List<CollaboratorResponseDto> contestCollaborators(Long contestId);

    void removeCollaborator(Long id);
}
