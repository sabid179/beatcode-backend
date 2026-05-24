package com.beat_code.demo.dto.collaboratorDTOs;

import com.beat_code.demo.model.Collaborator;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.Problem;
import com.beat_code.demo.model.User;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CollaboratorResponseDto {

    private Long id;

    private ResourceType resourceType;

    private Problem problem;
    private Contest contest;
    private User collaborator;

    private CollaboratorStatus status;

    public static CollaboratorResponseDto fromCollaborator(Collaborator collaborator) {
        CollaboratorResponseDto responseDto = new CollaboratorResponseDto();
        responseDto.id = collaborator.getId();
        responseDto.resourceType = collaborator.getResourceType();
        responseDto.problem = collaborator.getProblem();
        responseDto.contest = collaborator.getContest();
        responseDto.collaborator = collaborator.getCollaborator();
        responseDto.status = collaborator.getStatus();
        return responseDto;
    }
}
