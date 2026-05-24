package com.beat_code.demo.dto.CollaboratorDTOs;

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
        CollaboratorResponseDto response = new CollaboratorResponseDto();
        response.id = collaborator.getId();
        response.resourceType = collaborator.getResourceType();
        response.problem = collaborator.getProblem();
        response.contest = collaborator.getContest();
        response.collaborator = collaborator.getCollaborator();
        response.status = collaborator.getStatus();
        return response;
    }
}
