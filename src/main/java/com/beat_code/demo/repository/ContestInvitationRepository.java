package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestInvitationRepository extends JpaRepository<ContestInvitation, Long> {
}
