package com.beat_code.demo.model;

import com.beat_code.demo.model.enums.PostType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "updates_post")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdatesPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PostType postType;

    private String postTitle;

    @Column(columnDefinition = "TEXT")
    private String postDescription;

    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    private String actionUrl;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
