package com.beat_code.demo.service.serviceImlplementation;

import com.beat_code.demo.dto.CollaboratorDto;
import com.beat_code.demo.model.Collaborator;
import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import com.beat_code.demo.repository.CollaboratorRepository;
import com.beat_code.demo.service.CollaboratorService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CollaboratorServiceImplement implements CollaboratorService {

    private final CollaboratorRepository collaboratorRepository;

    public CollaboratorServiceImplement(CollaboratorRepository collaboratorRepository) {
        this.collaboratorRepository = collaboratorRepository;
    }
    @Override
    public CollaboratorDto addCollaborator(CollaboratorDto collaboratorDto) {
        Collaborator collaborator = new Collaborator();
        collaborator.setResourceType(collaboratorDto.getResourceType());
        collaborator.setProblemId(collaboratorDto.getProblemId());
        collaborator.setContestId(collaboratorDto.getContestId());
        collaborator.setCollaboratorId(collaboratorDto.getCollaboratorId());
        collaborator.setStatus(CollaboratorStatus.PENDING);

        Collaborator updatedCollaborator= collaboratorRepository.save(collaborator);
        return new CollaboratorDto(
                updatedCollaborator.getResourceType(),
                updatedCollaborator.getProblemId(),
                updatedCollaborator.getContestId(),
                updatedCollaborator.getCollaboratorId(),
                updatedCollaborator.getStatus()
        );
    }

    public List<Collaborator> getAllCollaborators(
            ResourceType resourceType,
            Integer problemId,
            Integer contestId
    ) {

        if (resourceType == null) {
            throw new IllegalArgumentException("resourceType is required");
        }

        switch (resourceType) {

            case PROBLEM:
                if (problemId == null) {
                    throw new IllegalArgumentException("problemId is required");
                }
                return collaboratorRepository.findByProblemId(problemId);

            case CONTEST:
                if (contestId == null) {
                    throw new IllegalArgumentException("contestId is required");
                }
                return collaboratorRepository.findByContestId(contestId);

            default:
                throw new IllegalArgumentException("Invalid resourceType: " + resourceType);
        }
    }

    @Override
    public Collaborator updateStatus(
            Integer id,
            String status
    ) {

        Collaborator collaborator = collaboratorRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Collaborator not found")
                );

        collaborator.setStatus(
                CollaboratorStatus.valueOf(status.toUpperCase())
        );

        return collaboratorRepository.save(collaborator);
    }
}
