package com.beat_code.demo.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "contest_clarifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContestClarification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contest_id", nullable = false)
    private Contest contest;

    @ManyToOne
    @JoinColumn(name = "contestant_id", nullable = false)
    private User contestant;

    @Column(columnDefinition = "TEXT")
    private String queryText;

    @Column(columnDefinition = "TEXT")
    private String clarificationText;

    @ManyToOne
    @JoinColumn(name = "clarified_by")
    private User clarifiedBy;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime queryDateTime;
}
