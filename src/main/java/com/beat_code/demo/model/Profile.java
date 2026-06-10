package com.beat_code.demo.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String avatarUrl;
    private String bio;
    private String institution;
    private String city;
    private String country;

    private Integer solvePoints;
    private Integer contributionPoints;

    @UpdateTimestamp
    private LocalDateTime lastUpdatedAt;
}
