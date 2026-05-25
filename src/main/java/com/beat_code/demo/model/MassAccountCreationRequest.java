package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.RequestStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "mass_account_creation_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MassAccountCreationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contest_id", nullable = false)
    private Contest contest;

    private Integer requiredAccounts;

    @Column(columnDefinition = "TEXT")
    private String csv;

    @Column(columnDefinition = "TEXT")
    private String requestLetter;

    @CreationTimestamp
    private LocalDateTime requestDateTime;

    @Enumerated(EnumType.STRING)
    private RequestStatus requestStatus;
}
