package com.beat_code.demo.repository;

import com.beat_code.demo.model.Snippet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SnippetRepository extends JpaRepository<Snippet, Long> {

    List <Snippet> findByOwner_Id(Long ownerId);
}
