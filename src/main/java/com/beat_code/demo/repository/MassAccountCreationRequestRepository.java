package com.beat_code.demo.repository;

import com.beat_code.demo.model.MassAccountCreationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MassAccountCreationRequestRepository extends JpaRepository<MassAccountCreationRequest, Long> {

    MassAccountCreationRequest findByContest_Id(Long contestId);
}
