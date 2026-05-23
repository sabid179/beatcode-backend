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

    // NOTE: field name says Contest ID but FK is USERS → likely typo
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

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
