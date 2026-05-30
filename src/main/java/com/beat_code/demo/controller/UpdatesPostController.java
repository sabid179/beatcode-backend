package com.beat_code.demo.controller;

import com.beat_code.demo.dto.updatesPostDTOs.UpdatesPostResponseDto;
import com.beat_code.demo.dto.updatesPostDTOs.UpdatesPostRequestDto;

import com.beat_code.demo.service.UpdatesPostService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/updates-posts")
@RequiredArgsConstructor
public class UpdatesPostController {

    private final UpdatesPostService updatesPostService;

    @GetMapping
    public ResponseEntity<List<UpdatesPostResponseDto>> getAllPosts() {
        List<UpdatesPostResponseDto> posts = updatesPostService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UpdatesPostResponseDto> getPostById(@PathVariable Long id) {
        UpdatesPostResponseDto post = updatesPostService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    @PostMapping
    public ResponseEntity<UpdatesPostResponseDto> createPost(
            @RequestBody UpdatesPostRequestDto requestDto
    ) {
        UpdatesPostResponseDto post = updatesPostService.createPost(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UpdatesPostResponseDto> updatePost(
            @PathVariable Long id,
            @RequestBody UpdatesPostRequestDto requestDto
    ) {
        UpdatesPostResponseDto updatedPost = updatesPostService.updatePost(id, requestDto);
        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        updatesPostService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
