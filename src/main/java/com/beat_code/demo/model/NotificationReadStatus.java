package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.ReadStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notification_read_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationReadStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "notification_id", nullable = false)
    private Notification notification;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private ReadStatus status;
}
