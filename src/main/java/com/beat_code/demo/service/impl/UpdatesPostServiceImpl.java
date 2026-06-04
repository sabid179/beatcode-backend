package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.updatesPostDTOs.UpdatesPostResponseDto;
import com.beat_code.demo.dto.updatesPostDTOs.UpdatesPostRequestDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UpdatesPostNotFoundException;

import com.beat_code.demo.model.UpdatesPost;

import com.beat_code.demo.repository.UpdatesPostRepository;

import com.beat_code.demo.service.UpdatesPostService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UpdatesPostServiceImpl implements UpdatesPostService {

    private final UpdatesPostRepository updatesPostRepository;

    @Override
    public List<UpdatesPostResponseDto> getAllPosts() {
        return updatesPostRepository.findAll()
                .stream()
                .map(UpdatesPostResponseDto::fromUpdatesPost)
                .toList();
    }

    @Override
    public UpdatesPostResponseDto getPostById(Long id) {
        UpdatesPost post = updatesPostRepository.findById(id)
                .orElseThrow(() -> new UpdatesPostNotFoundException(id));
        return UpdatesPostResponseDto.fromUpdatesPost(post);
    }

    @Override
    public UpdatesPostResponseDto createPost(UpdatesPostRequestDto requestDto) {
        UpdatesPost post = new UpdatesPost();
        post.setPostType(requestDto.getPostType());
        post.setPostTitle(requestDto.getPostTitle());
        post.setPostDescription(requestDto.getPostDescription());
        post.setImageUrl(requestDto.getImageUrl());
        post.setActionUrl(requestDto.getActionUrl());

        UpdatesPost updatedPost = updatesPostRepository.save(post);
        return UpdatesPostResponseDto.fromUpdatesPost(updatedPost);
    }

    @Override
    public UpdatesPostResponseDto updatePost(Long id, UpdatesPostRequestDto requestDto) {
        UpdatesPost post = updatesPostRepository.findById(id)
                .orElseThrow(() -> new UpdatesPostNotFoundException(id));

        if (requestDto.getPostType() != null) {
            post.setPostType(requestDto.getPostType());
        }

        if (requestDto.getPostTitle() != null) {
            post.setPostTitle(requestDto.getPostTitle());
        }

        if (requestDto.getPostDescription() != null) {
            post.setPostDescription(requestDto.getPostDescription());
        }

        if (requestDto.getImageUrl() != null) {
            post.setImageUrl(requestDto.getImageUrl());
        }

        if (requestDto.getActionUrl() != null) {
            post.setActionUrl(requestDto.getActionUrl());
        }

        UpdatesPost updatedPost = updatesPostRepository.save(post);
        return UpdatesPostResponseDto.fromUpdatesPost(updatedPost);
    }

    @Override
    public void deletePost(Long id) {
        UpdatesPost post = updatesPostRepository.findById(id)
                .orElseThrow(() -> new UpdatesPostNotFoundException(id));
        updatesPostRepository.delete(post);
    }
}
