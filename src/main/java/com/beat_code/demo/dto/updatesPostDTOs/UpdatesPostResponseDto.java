package com.beat_code.demo.dto.updatesPostDTOs;

import com.beat_code.demo.model.UpdatesPost;

import com.beat_code.demo.model.enums.PostType;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UpdatesPostResponseDto {

    private Long id;

    private PostType postType;
    private String postTitle;
    private String postDescription;

    private String actionUrl;
    private String imageUrl;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static UpdatesPostResponseDto fromUpdatesPost(UpdatesPost updatesPost) {
        UpdatesPostResponseDto responseDto = new UpdatesPostResponseDto();
        responseDto.id = updatesPost.getId();
        responseDto.postType = updatesPost.getPostType();
        responseDto.postTitle = updatesPost.getPostTitle();
        responseDto.postDescription = updatesPost.getPostDescription();
        responseDto.actionUrl = updatesPost.getActionUrl();
        responseDto.imageUrl = updatesPost.getImageUrl();
        responseDto.createdAt = updatesPost.getCreatedAt();
        responseDto.updatedAt = updatesPost.getUpdatedAt();
        return responseDto;
    }
}
