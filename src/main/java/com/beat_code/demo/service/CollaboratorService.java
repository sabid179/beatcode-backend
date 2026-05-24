package com.beat_code.demo.service;

import com.beat_code.demo.dto.CollaboratorDTOs.CollaboratorRequestDto;
import com.beat_code.demo.dto.CollaboratorDTOs.CollaboratorResponseDto;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;

import java.util.List;

public interface CollaboratorService {
    CollaboratorResponseDto addCollaborator(CollaboratorRequestDto collaboratorDto);

    List<CollaboratorResponseDto> getAllCollaborators(ResourceType resourceType, Long problemId, Long contestId);

    CollaboratorResponseDto updateStatus(Long id, CollaboratorStatus status);

}
