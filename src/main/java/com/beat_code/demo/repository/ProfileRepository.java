package com.beat_code.demo.repository;

import com.beat_code.demo.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
    boolean existsByUser_Id(Long userId);

    Profile findByUser_Id(Long userId);
}
