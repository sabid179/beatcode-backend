package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestParticipantRepository extends JpaRepository<ContestParticipant, Long> {

    List<ContestParticipant> findByContest_Id(Long contestId);

    boolean existsByContest_IdAndParticipant_Id(Long contestId, Long participantId);

    @Query("SELECT cp.contest.id FROM ContestParticipant cp WHERE cp.participant.id = :userId")
    List<Long> findContestIdsByParticipantId(@Param("userId") Long userId);

    @Query("SELECT cp FROM ContestParticipant cp WHERE cp.participant.id = :userId")
    List<ContestParticipant> findByParticipant_Id(@Param("userId") Long userId);
}