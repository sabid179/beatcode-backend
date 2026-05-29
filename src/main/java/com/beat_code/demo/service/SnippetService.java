package com.beat_code.demo.service;

import com.beat_code.demo.dto.snippetDTOs.SnippetRequestDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetResponseDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetUpdateRequestDto;

import java.util.List;

public interface SnippetService {

    SnippetResponseDto createSnippet(SnippetRequestDto snippetRequestDto);

    SnippetResponseDto getSnippet(Long id);

    List<SnippetResponseDto> getAllSnippetsOfAUser(Long userId);

    SnippetResponseDto updateSnippet(Long id, SnippetUpdateRequestDto snippetUpdateRequestDto);

    void deleteSnippet(Long id);
}
