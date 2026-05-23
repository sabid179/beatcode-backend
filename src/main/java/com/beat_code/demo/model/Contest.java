package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.ContestMode;
import com.beat_code.demo.model.enums.HostingStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "contests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "host_id", nullable = false)
    private User host;

    private String contestTitle;

    private LocalDateTime startDateTime;

    private LocalDateTime endDateTime;

    @Enumerated(EnumType.STRING)
    private ContestMode contestMode;

    @Enumerated(EnumType.STRING)
    private HostingStatus hostingStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
