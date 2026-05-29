package com.beat_code.demo.controller;

import com.beat_code.demo.dto.snippetDTOs.SnippetResponseDto;
import com.beat_code.demo.service.SnippetService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final SnippetService snippetService;

    @GetMapping("/{id}/snippets")
    public ResponseEntity<List<SnippetResponseDto>> getAllSnippetsOfAUser(
            @PathVariable Long id
    ) {
        List<SnippetResponseDto> snippetResponseDtoList = snippetService.getAllSnippetsOfAUser(id);
        return ResponseEntity.ok(snippetResponseDtoList);
    }

}
