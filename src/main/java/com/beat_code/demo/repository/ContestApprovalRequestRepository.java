package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestApprovalRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestApprovalRequestRepository extends JpaRepository<ContestApprovalRequest, Long> {
}
