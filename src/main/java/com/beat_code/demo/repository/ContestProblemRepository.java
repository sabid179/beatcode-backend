package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestProblemRepository extends JpaRepository<ContestProblem, Long> {

    List<ContestProblem> findByContestId(Long contestId);

    boolean existsByContestIdAndProblemId(Long contestId, Long problemId);

    @Query("SELECT cp.contest.id FROM ContestProblem cp WHERE cp.problem.setter.id = :setterId")
    List<Long> findContestIdsBySetterId(@Param("setterId") Long setterId);
}