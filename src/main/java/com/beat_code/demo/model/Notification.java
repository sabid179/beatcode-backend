package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.NotificationType;
import com.beat_code.demo.model.enums.TargetReceiver;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TargetReceiver targetReceiver;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // individual receiver (optional)

    @ManyToOne
    @JoinColumn(name = "contest_id")
    private Contest contest;

    @ManyToOne
    @JoinColumn(name = "setter_id")
    private User setter;

    @Enumerated(EnumType.STRING)
    private NotificationType notificationType;

    private String notificationTitle;

    @Column(columnDefinition = "TEXT")
    private String notificationBody;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
