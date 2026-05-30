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
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class UpdatesPostController {

    private final UpdatesPostService updatesPostService;

    @GetMapping
    public ResponseEntity<List<UpdatesPostResponseDto>> getAllPosts() {
        List<UpdatesPostResponseDto> posts = updatesPostService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @PostMapping
    public ResponseEntity<UpdatesPostResponseDto> createPost(@RequestBody UpdatesPostRequestDto requestDto) {
        UpdatesPostResponseDto post = updatesPostService.createPost(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UpdatesPostResponseDto> updatePost(@PathVariable Long id,@RequestBody UpdatesPostRequestDto requestDto) {
        UpdatesPostResponseDto updatedPost = updatesPostService.updatePost(id, requestDto);
        return ResponseEntity.ok(updatedPost);
    }
}
