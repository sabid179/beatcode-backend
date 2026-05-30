package com.beat_code.demo.repository;

import com.beat_code.demo.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    UserRole findByUser_Id(Long id);
    boolean existsByUser_Id(Long id);
}
