package com.beat_code.demo.repository;

import com.beat_code.demo.model.Notification;
import com.beat_code.demo.model.enums.TargetReceiver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUser_Id(Long userId);

    List<Notification> findByTargetReceiverAndUser_Id(TargetReceiver targetReceiver, Long userId);

    List<Notification> findByTargetReceiverAndContest_IdIn(TargetReceiver targetReceiver, List<Long> contestIds);

    List<Notification> findByTargetReceiver(TargetReceiver targetReceiver);

    @Query("SELECT n FROM Notification n WHERE " +
            "n.targetReceiver = 'EVERYONE' OR " +
            "(n.targetReceiver = 'INDIVIDUAL' AND n.user.id = :userId) OR " +
            "(n.targetReceiver = 'CONTESTANT' AND n.contest.id IN :contestIds) OR " +
            "(n.targetReceiver = 'SETTER' AND n.contest.id IN :contestIds) OR " +
            "(n.targetReceiver = 'HOST' AND n.contest.id IN :contestIds)")
    List<Notification> findNotificationsForUser(@Param("userId") Long userId,
                                                @Param("contestIds") Collection<Long> contestIds);
}