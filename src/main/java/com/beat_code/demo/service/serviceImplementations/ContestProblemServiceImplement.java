package com.beat_code.demo.service.serviceImplementations;

import com.beat_code.demo.dto.contestProblemDTOs.ContestProblemResponseDto;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions.ContestProblemAlreadyExistsException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProblemNotFoundException;
import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.ContestProblem;
import com.beat_code.demo.model.Problem;
import com.beat_code.demo.repository.ContestProblemRepository;
import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.ProblemRepository;
import com.beat_code.demo.service.ContestProblemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContestProblemServiceImplement implements ContestProblemService {

    private final ContestProblemRepository contestProblemRepository;
    private final ContestRepository contestRepository;
    private final ProblemRepository problemRepository;

    public ContestProblemServiceImplement(ContestProblemRepository contestProblemRepository,ContestRepository contestRepository,ProblemRepository problemRepository) {
        this.contestProblemRepository = contestProblemRepository;
        this.contestRepository = contestRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    public List<ContestProblemResponseDto> getContestProblems(Long contestId) {
        contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        return contestProblemRepository.findByContestId(contestId)
                .stream()
                .map(ContestProblemResponseDto::fromContestProblem)
                .toList();
    }

    @Override
    public ContestProblemResponseDto addProblemToContest(Long contestId, Long problemId) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException(contestId));
        
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ProblemNotFoundException(problemId));
        
        if (contestProblemRepository.existsByContestIdAndProblemId(contestId, problemId)) {
            throw new ContestProblemAlreadyExistsException(contestId, problemId);
        }
        
        ContestProblem contestProblem = new ContestProblem();
        contestProblem.setContest(contest);
        contestProblem.setProblem(problem);
        
        ContestProblem savedCp = contestProblemRepository.save(contestProblem);
        
        return ContestProblemResponseDto.fromContestProblem(savedCp);
    }

    @Override
    public void removeProblemFromContest(Long contestId, Long problemId) {
        ContestProblem contestProblem = contestProblemRepository.findByContestId(contestId)
                                        .stream()
                                        .filter(cp -> cp.getProblem().getId().equals(problemId))
                                        .findFirst()
                                        .orElseThrow(() -> new ProblemNotFoundException(problemId));
        
        contestProblemRepository.delete(contestProblem);
    }
}
