package com.beat_code.demo.service;

import com.beat_code.demo.dto.updatesPostDTOs.UpdatesPostResponseDto;
import com.beat_code.demo.dto.updatesPostDTOs.UpdatesPostRequestDto;

import java.util.List;

public interface UpdatesPostService {
    
    List<UpdatesPostResponseDto> getAllPosts();

    UpdatesPostResponseDto getPostById(Long id);
    
    UpdatesPostResponseDto createPost(UpdatesPostRequestDto requestDto);
    
    UpdatesPostResponseDto updatePost(Long id, UpdatesPostRequestDto requestDto);

    void deletePost(Long id);
}
