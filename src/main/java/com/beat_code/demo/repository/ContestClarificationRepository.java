package com.beat_code.demo.repository;

import com.beat_code.demo.model.ContestClarification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContestClarificationRepository extends JpaRepository<ContestClarification, Long> {
}
