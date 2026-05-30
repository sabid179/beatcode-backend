package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestInvitationRepository extends JpaRepository<ContestInvitation, Long> {
    List<ContestInvitation> findByContestId(Long contestId);
    List<ContestInvitation> findByUserId(Long userId);
    boolean existsByContestIdAndUserId(Long contestId, Long userId);
}
