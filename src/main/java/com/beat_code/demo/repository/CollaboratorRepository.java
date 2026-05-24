package com.beat_code.demo.repository;

import com.beat_code.demo.model.Collaborator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CollaboratorRepository extends JpaRepository<Collaborator,Integer> {
    List<Collaborator> findByProblemId(Integer problemId);

    List<Collaborator> findByContestId(Integer contestId);
}
