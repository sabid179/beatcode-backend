package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContestInvitationRepository extends JpaRepository<ContestInvitation, Long> {
    List<ContestInvitation> findByContest_Id(Long contestId);
    List<ContestInvitation> findByUser_Id(Long userId);
    boolean existsByContest_IdAndUser_Id(Long contestId, Long userId);
}
