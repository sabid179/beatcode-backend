package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRequestDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantRoleChangeRequestDto;

import com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions.ContestParticipantAlreadyExistsException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestParticipantNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;

import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestParticipant;
import com.beat_code.demo.model.User;

import com.beat_code.demo.repository.ContestParticipantRepository;
import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.ContestParticipantService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContestParticipantServiceImpl implements ContestParticipantService {

    private final ContestParticipantRepository contestParticipantRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;

    @Override
    public List<ContestParticipantResponseDto> getContestParticipants(Long contestId) {
        contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        return contestParticipantRepository.findByContest_Id(contestId)
                .stream()
                .map(ContestParticipantResponseDto::fromContestParticipant)
                .toList();
    }

    @Override
    public ContestParticipantResponseDto addParticipantToContest(
            ContestParticipantRequestDto contestParticipantRequestDto
    ) {
        Contest contest = contestRepository.findById(contestParticipantRequestDto.getContestId())
                .orElseThrow(() -> new ContestNotFoundException(
                        contestParticipantRequestDto.getContestId()
                ));
        
        User participant = userRepository.findById(contestParticipantRequestDto.getParticipantId())
                .orElseThrow(() -> new UserNotFoundException(
                        contestParticipantRequestDto.getParticipantId()
                ));
        
        if (contestParticipantRepository.existsByContest_IdAndParticipant_Id(
                contestParticipantRequestDto.getContestId(),
                contestParticipantRequestDto.getParticipantId()
        )) {
            throw new ContestParticipantAlreadyExistsException(
                    contestParticipantRequestDto.getContestId(),
                    contestParticipantRequestDto.getParticipantId()
            );
        }
        
        ContestParticipant contestParticipant = new ContestParticipant();
        contestParticipant.setContest(contest);
        contestParticipant.setParticipant(participant);
        contestParticipant.setParticipantRole(contestParticipantRequestDto.getParticipantRole());
        
        ContestParticipant savedParticipant = contestParticipantRepository.save(contestParticipant);
        return ContestParticipantResponseDto.fromContestParticipant(savedParticipant);
    }

    @Override
    public ContestParticipantResponseDto updateParticipantRoleById(
            Long participantId,
            ContestParticipantRoleChangeRequestDto contestParticipantRoleChangeRequestDto) {
        ContestParticipant contestParticipant = contestParticipantRepository.findById(participantId)
                .orElseThrow(() -> new ContestParticipantNotFoundException(participantId));

        if (contestParticipantRoleChangeRequestDto.getParticipantRole() != null) {
            contestParticipant.setParticipantRole(contestParticipantRoleChangeRequestDto.getParticipantRole());
        }

        ContestParticipant updatedCp = contestParticipantRepository.save(contestParticipant);
        return ContestParticipantResponseDto.fromContestParticipant(updatedCp);
    }

    @Override
    public void removeParticipantById(Long participantId) {
        ContestParticipant contestParticipant = contestParticipantRepository.findById(participantId)
                .orElseThrow(() -> new ContestParticipantNotFoundException(participantId));
        contestParticipantRepository.delete(contestParticipant);
    }
}
