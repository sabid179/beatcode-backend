package com.beat_code.demo.dto.collaboratorDTOs;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Collaborator;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;

import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CollaboratorResponseDto {

    private Long id;

    private ResourceType resourceType;

    private ProblemResponseDto problem;
    private ContestResponseDto contest;
    private UserResponseDto collaborator;

    private CollaboratorStatus status;

    public static CollaboratorResponseDto fromCollaborator(Collaborator collaborator) {
        CollaboratorResponseDto responseDto = new CollaboratorResponseDto();
        responseDto.id = collaborator.getId();
        responseDto.resourceType = collaborator.getResourceType();
        responseDto.problem = collaborator.getProblem() != null?
                ProblemResponseDto.fromProblem(collaborator.getProblem())
        : null;
        responseDto.contest = collaborator.getContest() != null?
                ContestResponseDto.fromContest(collaborator.getContest())
        : null;
        responseDto.collaborator = collaborator.getCollaborator() != null?
                UserResponseDto.fromUser(collaborator.getCollaborator())
        : null;
        responseDto.status = collaborator.getStatus();
        return responseDto;
    }
}
