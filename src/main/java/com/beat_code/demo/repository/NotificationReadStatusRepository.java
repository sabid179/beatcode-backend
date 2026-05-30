package com.beat_code.demo.repository;

import com.beat_code.demo.model.NotificationReadStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationReadStatusRepository extends JpaRepository<NotificationReadStatus, Long> {

    NotificationReadStatus findByNotification_IdAndUser_Id(Long notificationId, Long userId);

    boolean existsByNotification_IdAndUser_Id(Long notificationId, Long userId);
}
