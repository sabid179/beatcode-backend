package com.beat_code.demo.repository;

import com.beat_code.demo.model.Contest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestRepository extends JpaRepository<Contest, Long> {

    @Query("SELECT c.id FROM Contest c WHERE c.host.id = :userId")
    List<Long> findContestIdsByHostId(@Param("userId") Long userId);

    @Query("SELECT DISTINCT cp.contest.id FROM ContestProblem cp WHERE cp.problem.setter.id = :userId")
    List<Long> findContestIdsBySetterId(@Param("userId") Long userId);

    List<Contest> findByHost_Id(Long hostId);
}