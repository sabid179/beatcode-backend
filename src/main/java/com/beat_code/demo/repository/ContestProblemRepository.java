package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestProblemRepository extends JpaRepository<ContestProblem, Long> {
    List<ContestProblem> findByContestId(Long contestId);
    boolean existsByContestIdAndProblemId(Long contestId, Long problemId);
}
