package com.beat_code.demo.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "contest_approval_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContestApprovalRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contest_id", nullable = false)
    private Contest contest;

    @Column(columnDefinition = "TEXT")
    private String requestLetter;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
