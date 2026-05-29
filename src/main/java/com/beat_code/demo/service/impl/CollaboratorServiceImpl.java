package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorRequestDto;
import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorResponseDto;

import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorUpdateStatusRequestDto;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.CollaboratorNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProblemNotFoundException;

import com.beat_code.demo.model.Collaborator;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.Problem;
import com.beat_code.demo.model.User;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;

import com.beat_code.demo.repository.CollaboratorRepository;
import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.ProblemRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.CollaboratorService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CollaboratorServiceImpl implements CollaboratorService {

    private final CollaboratorRepository collaboratorRepository;
    private final ProblemRepository problemRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;

    @Override
    public CollaboratorResponseDto addCollaborator(CollaboratorRequestDto dto) {
        Collaborator collaborator = new Collaborator();

        Problem problem = problemRepository.findById(dto.getProblemId())
                .orElseThrow(() -> new ProblemNotFoundException(dto.getProblemId()));

        Contest contest = contestRepository.findById(dto.getContestId())
                .orElseThrow(() -> new ContestNotFoundException(dto.getContestId()));

        User user = userRepository.findById(dto.getCollaboratorId())
                .orElseThrow(() -> new CollaboratorNotFoundException(dto.getCollaboratorId()));

        collaborator.setResourceType(dto.getResourceType());
        collaborator.setProblem(problem);
        collaborator.setContest(contest);
        collaborator.setCollaborator(user);
        collaborator.setStatus(CollaboratorStatus.PENDING);

        Collaborator updatedCollaborator = collaboratorRepository.save(collaborator);

        return CollaboratorResponseDto.fromCollaborator(updatedCollaborator);
    }


    @Override
    public List<CollaboratorResponseDto> getAllCollaborators(
            ResourceType resourceType,
            Long problemId,
            Long contestId
    ) {

        if (resourceType == null) {
            return List.of();
        }

        List<Collaborator> list;

        switch (resourceType) {

            case PROBLEM:
                if (problemId == null) return List.of();
                list = collaboratorRepository.findByProblem_Id(problemId);
                break;

            case CONTEST:
                if (contestId == null) return List.of();
                list = collaboratorRepository.findByContest_Id(contestId);
                break;

            default:
                return List.of();
        }

        return list.stream()
                .map(CollaboratorResponseDto::fromCollaborator)
                .toList();
    }

    @Override
    public CollaboratorResponseDto updateStatus(
            Long id,
            CollaboratorUpdateStatusRequestDto collaboratorUpdateStatusRequestDto
    ) {

        Collaborator collaborator = collaboratorRepository
                .findById(id)
                .orElseThrow(() -> new CollaboratorNotFoundException(id));

        if (collaboratorUpdateStatusRequestDto.getStatus() != null) {
        collaborator.setStatus(collaboratorUpdateStatusRequestDto.getStatus());
        }

        Collaborator saved = collaboratorRepository.save(collaborator);

        return CollaboratorResponseDto.fromCollaborator(saved);
    }

    @Override
    public List<CollaboratorResponseDto> problemCollaborators(Long problemId) {
        List<Collaborator> collaborators =
                collaboratorRepository.findByProblem_Id(problemId);
        return collaborators
                .stream()
                .map(CollaboratorResponseDto::fromCollaborator)
                .toList();
    }

    @Override
    public List<CollaboratorResponseDto> contestCollaborators(Long contestId) {
        List<Collaborator> collaborators =
                collaboratorRepository.findByContest_Id(contestId);
        return collaborators
                .stream()
                .map(CollaboratorResponseDto::fromCollaborator)
                .toList();
    }

    @Override
    public void removeCollaborator(Long id) {
        if (!collaboratorRepository.existsById(id)) {
            throw new CollaboratorNotFoundException(id);
        }
        collaboratorRepository.deleteById(id);
    }

}
