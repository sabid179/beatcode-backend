package com.beat_code.demo.config;

import com.beat_code.demo.model.enums.PostType;

import com.beat_code.demo.repository.UpdatesPostRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class UpdatesPostDataInitializer implements CommandLineRunner {

    private final UpdatesPostRepository updatesPostRepository;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        seedPostIfMissing(
                PostType.ANNOUNCEMENT,
                "Welcome to BeatCode",
                "Platform seeded with sample data."
        );

        seedPostIfMissing(
                PostType.INFORMATION,
                "New problems added",
                "Several beginner-friendly problems now available."
        );
    }

    private void seedPostIfMissing(PostType postType, String postTitle, String postDescription) {

        LocalDateTime now = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(now);

        jdbcTemplate.update(
                """
                        insert into updates_post (post_type, post_title, post_description, image_url, action_url, created_at, updated_at)
                        values (?, ?, ?, ?, ?, ?, ?)
                        """,
                postType.name(),
                postTitle,
                postDescription,
                null,
                null,
                timestamp,
                timestamp
        );
    }
}