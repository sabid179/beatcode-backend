package com.beat_code.demo.dto.snippetDTOs;

import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.model.Snippet;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SnippetResponseDto {

    private Long id;
    private UserResponseDto owner;

    private String snippetTitle;
    private String languageCode;
    private String snippetCode;

    private LocalDateTime createdAt;
    private LocalDateTime lastUpdatedAt;

    public static SnippetResponseDto fromSnippet(Snippet snippet) {
        SnippetResponseDto responseDto = new SnippetResponseDto();
        responseDto.id = snippet.getId();
        responseDto.owner = snippet.getOwner() != null?
                UserResponseDto.fromUser(snippet.getOwner())
        : null;
        responseDto.snippetTitle = snippet.getSnippetTitle();
        responseDto.languageCode = snippet.getLanguageCode();
        responseDto.snippetCode = snippet.getSnippetCode();
        responseDto.createdAt = snippet.getCreatedAt();
        responseDto.lastUpdatedAt = snippet.getLastUpdatedAt();
        return responseDto;
    }
}
