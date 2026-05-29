package com.beat_code.demo.controller;

import com.beat_code.demo.dto.snippetDTOs.SnippetRequestDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetResponseDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetUpdateRequestDto;

import com.beat_code.demo.service.SnippetService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/snippets")
@RequiredArgsConstructor
public class SnippetController {

    private final SnippetService snippetService;

    @PostMapping
    public ResponseEntity<SnippetResponseDto> createSnippet(
            @RequestBody SnippetRequestDto snippetRequestDto
    ) {
        SnippetResponseDto responseDto = snippetService.createSnippet(snippetRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SnippetResponseDto> getSnippet(
            @PathVariable Long id
    ) {
        SnippetResponseDto responseDto = snippetService.getSnippet(id);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SnippetResponseDto> updateSnippet(
            @PathVariable Long id,
            @RequestBody SnippetUpdateRequestDto snippetUpdateRequestDto
    ) {
        SnippetResponseDto updatedSnippet = snippetService.updateSnippet(id, snippetUpdateRequestDto);
        return ResponseEntity.ok(updatedSnippet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSnippet(
            @PathVariable Long id
    ) {
        snippetService.deleteSnippet(id);
        return ResponseEntity.noContent().build();
    }

}
