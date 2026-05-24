package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "collaborators")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Collaborator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Enumerated(EnumType.STRING)
    private ResourceType resourceType;
    private Integer problemId;
    private Integer contestId;
    private Integer collaboratorId;
    @Enumerated(EnumType.STRING)
    private CollaboratorStatus status;
}
