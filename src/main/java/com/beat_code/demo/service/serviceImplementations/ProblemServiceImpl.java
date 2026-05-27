package com.beat_code.demo.service.serviceImplementations;

import com.beat_code.demo.dto.problemDTOs.ProblemRequestDto;
import com.beat_code.demo.dto.problemDTOs.ProblemResponseDto;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ProblemNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;
import com.beat_code.demo.model.Problem;
import com.beat_code.demo.model.User;
import com.beat_code.demo.repository.ProblemRepository;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.service.ProblemService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProblemServiceImpl implements ProblemService {

    private final ProblemRepository problemRepository;
    private final UserRepository userRepository;

    public ProblemServiceImpl(ProblemRepository problemRepository,
                              UserRepository userRepository) {
        this.problemRepository = problemRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<ProblemResponseDto> getAllProblems() {
        List<Problem> allProblems = problemRepository.findAll();
        return allProblems.stream().map(ProblemResponseDto::fromProblem).toList();
    }

    @Override
    public ProblemResponseDto getProblem(Long id) {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new ProblemNotFoundException(id));
        return ProblemResponseDto.fromProblem(problem);
    }

    @Override
    public ProblemResponseDto createProblem(ProblemRequestDto problemRequestDto) {
        User setter = userRepository.findById(problemRequestDto.getSetterId())
                .orElseThrow(() -> new UserNotFoundException(problemRequestDto.getSetterId()));

        Problem problem = new Problem();
        problem.setSetter(setter);
        problem.setProblemTitle(problemRequestDto.getProblemTitle());
        problem.setTimeLimitMs(problemRequestDto.getTimeLimitMs());
        problem.setMemoryLimitMb(problemRequestDto.getMemoryLimitMb());
        problem.setProblemStatement(problemRequestDto.getProblemStatement());
        problem.setInputConstraints(problemRequestDto.getInputConstraints());
        problem.setOutputConstraints(problemRequestDto.getOutputConstraints());
        problem.setNotes(problemRequestDto.getNotes());
        problem.setHints(problemRequestDto.getHints());
        problem.setDifficulty(problemRequestDto.getDifficulty());
        problem.setSolutionTutorial(problemRequestDto.getSolutionTutorial());
        problem.setStatus(problemRequestDto.getStatus());

        Problem savedProblem = problemRepository.save(problem);
        return ProblemResponseDto.fromProblem(savedProblem);
    }

    @Override
    public ProblemResponseDto updateProblem(Long id, ProblemRequestDto problemRequestDto) {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() -> new ProblemNotFoundException(id));

        User setter = userRepository.findById(problemRequestDto.getSetterId())
                .orElseThrow(() -> new UserNotFoundException(problemRequestDto.getSetterId()));

        if (problemRequestDto.getProblemTitle() != null) {
            problem.setProblemTitle(problemRequestDto.getProblemTitle());
        }

        if (problemRequestDto.getTimeLimitMs() != null) {
            problem.setTimeLimitMs(problemRequestDto.getTimeLimitMs());
        }

        if (problemRequestDto.getMemoryLimitMb() != null) {
            problem.setMemoryLimitMb(problemRequestDto.getMemoryLimitMb());
        }

        if (problemRequestDto.getProblemStatement() != null) {
            problem.setProblemStatement(problemRequestDto.getProblemStatement());
        }

        if (problemRequestDto.getInputConstraints() != null) {
            problem.setInputConstraints(problemRequestDto.getInputConstraints());
        }

        if (problemRequestDto.getOutputConstraints() != null) {
            problem.setOutputConstraints(problemRequestDto.getOutputConstraints());
        }

        if (problemRequestDto.getNotes() != null) {
            problem.setNotes(problemRequestDto.getNotes());
        }

        if (problemRequestDto.getHints() != null) {
            problem.setHints(problemRequestDto.getHints());
        }

        if (problemRequestDto.getDifficulty() != null) {
            problem.setDifficulty(problemRequestDto.getDifficulty());
        }

        if (problemRequestDto.getSolutionTutorial() != null) {
            problem.setSolutionTutorial(problemRequestDto.getSolutionTutorial());
        }

        if (problemRequestDto.getStatus() != null) {
            problem.setStatus(problemRequestDto.getStatus());
        }

        Problem updatedProblem = problemRepository.save(problem);
        return ProblemResponseDto.fromProblem(updatedProblem);
    }

    @Override
    public void deleteProblem(Long id) {
        if (!problemRepository.existsById(id)) {
            throw new ProblemNotFoundException(id);
        }
        problemRepository.deleteById(id);
    }
}
