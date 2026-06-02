package com.beat_code.demo.repository;

import com.beat_code.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByHandle(String handle);

    User findByEmail(String email);

    boolean existsByHandle(String handle);

    boolean existsByEmail(String email);
}
