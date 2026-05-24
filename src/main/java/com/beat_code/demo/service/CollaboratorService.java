package com.beat_code.demo.service;

import com.beat_code.demo.dto.CollaboratorDto;
import com.beat_code.demo.model.Collaborator;
import com.beat_code.demo.model.enums.ResourceType;

import java.util.List;

public interface CollaboratorService {
    CollaboratorDto addCollaborator(CollaboratorDto collaboratorDto);

    List<Collaborator> getAllCollaborators(ResourceType resourceType, Integer problemId, Integer contestId);

    Collaborator updateStatus(Integer id, String status);

}
