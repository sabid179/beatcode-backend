package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.Verdict;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "submissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;

    @ManyToOne
    @JoinColumn(name = "contest_id")
    private Contest contest;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String languageCode;

    @Column(columnDefinition = "TEXT")
    private String solutionCode;

    private LocalDateTime submittedAt;

    @Enumerated(EnumType.STRING)
    private Verdict verdict;

    private Long executionTime;

    private Integer memoryUsage;
}
