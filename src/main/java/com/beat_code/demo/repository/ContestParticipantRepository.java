package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestParticipantRepository extends JpaRepository<ContestParticipant, Long> {
    List<ContestParticipant> findByContestId(Long contestId);
    ContestParticipant findByContestIdAndParticipantId(Long contestId, Long participantId);
    boolean existsByContestIdAndParticipantId(Long contestId, Long participantId);
    List<ContestParticipant> findByParticipantId(Long participantId);
}
