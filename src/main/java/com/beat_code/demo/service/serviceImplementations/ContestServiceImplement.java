package com.beat_code.demo.service.serviceImplementations;

import com.beat_code.demo.dto.contestDTOs.ContestRequestDto;
import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.User;
import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.service.ContestService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContestServiceImplement implements ContestService {
    
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;
    
    public ContestServiceImplement(ContestRepository contestRepository, UserRepository userRepository) {
        this.contestRepository = contestRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public List<ContestResponseDto> getAllContests() {
        return contestRepository.findAll()
                .stream()
                .map(ContestResponseDto::fromContest)
                .toList();
    }
    
    @Override
    public ContestResponseDto getContestById(Long id) {
        Contest contest = contestRepository.findById(id)
                .orElseThrow(() -> new ContestNotFoundException(id));
        return ContestResponseDto.fromContest(contest);
    }
    
    @Override
    public ContestResponseDto createContest(ContestRequestDto contestRequestDto) {
        User host = userRepository.findById(contestRequestDto.getHostId())
                .orElseThrow(() -> new UserNotFoundException(contestRequestDto.getHostId()));
        
        Contest contest = new Contest();
        contest.setHost(host);
        contest.setContestTitle(contestRequestDto.getContestTitle());
        contest.setStartDateTime(contestRequestDto.getStartDateTime());
        contest.setEndDateTime(contestRequestDto.getEndDateTime());
        contest.setContestMode(contestRequestDto.getContestMode());
        contest.setHostingStatus(contestRequestDto.getHostingStatus());
        
        Contest savedContest = contestRepository.save(contest);
        return ContestResponseDto.fromContest(savedContest);
    }
    
    @Override
    public ContestResponseDto updateContest(Long id, ContestRequestDto contestRequestDto) {
        Contest contest = contestRepository.findById(id)
                .orElseThrow(() -> new ContestNotFoundException(id));
        
        if (contestRequestDto.getHostId() != null) {
            User host = userRepository.findById(contestRequestDto.getHostId())
                    .orElseThrow(() -> new UserNotFoundException(contestRequestDto.getHostId()));
            contest.setHost(host);
        }
        
        if (contestRequestDto.getContestTitle() != null) {
            contest.setContestTitle(contestRequestDto.getContestTitle());
        }
        
        if (contestRequestDto.getStartDateTime() != null) {
            contest.setStartDateTime(contestRequestDto.getStartDateTime());
        }
        
        if (contestRequestDto.getEndDateTime() != null) {
            contest.setEndDateTime(contestRequestDto.getEndDateTime());
        }
        
        if (contestRequestDto.getContestMode() != null) {
            contest.setContestMode(contestRequestDto.getContestMode());
        }
        
        if (contestRequestDto.getHostingStatus() != null) {
            contest.setHostingStatus(contestRequestDto.getHostingStatus());
        }
        
        Contest updatedContest = contestRepository.save(contest);
        return ContestResponseDto.fromContest(updatedContest);
    }
    
    @Override
    public void deleteContest(Long id) {
        if (!contestRepository.existsById(id)) {
            throw new ContestNotFoundException(id);
        }
        contestRepository.deleteById(id);
    }
}
