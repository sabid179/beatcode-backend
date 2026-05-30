package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.dto.contestParticipantDTOs.ContestParticipantResponseDto;
import com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions.ContestParticipantAlreadyExistsException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestParticipantNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestParticipant;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.ParticipantRole;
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
        
        return contestParticipantRepository.findByContestId(contestId)
                .stream()
                .map(ContestParticipantResponseDto::fromContestParticipant)
                .toList();
    }

    @Override
    public ContestParticipantResponseDto addParticipantToContest(Long contestId, Long participantId, ParticipantRole role) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        User participant = userRepository.findById(participantId)
                .orElseThrow(() -> new UserNotFoundException(participantId));
        
        if (contestParticipantRepository.existsByContestIdAndParticipantId(contestId, participantId)) {
            throw new ContestParticipantAlreadyExistsException(contestId, participantId);
        }
        
        ContestParticipant contestParticipant = new ContestParticipant();
        contestParticipant.setContest(contest);
        contestParticipant.setParticipant(participant);
        contestParticipant.setParticipantRole(role);
        
        ContestParticipant savedpartParticipant = contestParticipantRepository.save(contestParticipant);
        return ContestParticipantResponseDto.fromContestParticipant(savedpartParticipant);
    }

    @Override
    public List<ContestResponseDto> getAllContestsOfUser(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        
        return contestParticipantRepository.findByParticipantId(userId)
                .stream()
                .map(contestParticipant -> ContestResponseDto.fromContest(contestParticipant.getContest()))
                .toList();
    }

    @Override
    public ContestParticipantResponseDto updateParticipantRoleById(Long participantId, ParticipantRole newRole) {
        ContestParticipant contestParticipant = contestParticipantRepository.findById(participantId)
                .orElseThrow(() -> new ContestParticipantNotFoundException(participantId));
                
        contestParticipant.setParticipantRole(newRole);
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
