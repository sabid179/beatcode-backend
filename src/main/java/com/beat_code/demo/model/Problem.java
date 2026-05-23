package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.ProblemDifficulty;
import com.beat_code.demo.model.enums.ProblemStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "problems")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // FK → User (setter/creator)
    @ManyToOne
    @JoinColumn(name = "setter_id", nullable = false)
    private User setter;

    private String problemTitle;

    private Long timeLimitMs;
    private Integer memoryLimitMb;

    @Column(columnDefinition = "TEXT")
    private String problemStatement;

    @Column(columnDefinition = "TEXT")
    private String inputConstraints;

    @Column(columnDefinition = "TEXT")
    private String outputConstraints;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(columnDefinition = "TEXT")
    private String hints;

    @Enumerated(EnumType.STRING)
    private ProblemDifficulty difficulty;

    @Column(columnDefinition = "TEXT")
    private String solutionTutorial;

    @Enumerated(EnumType.STRING)
    private ProblemStatus status;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdatedAt;
}
