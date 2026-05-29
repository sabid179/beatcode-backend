package com.beat_code.demo.controller;

import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorRequestDto;
import com.beat_code.demo.dto.collaboratorDTOs.CollaboratorResponseDto;

import com.beat_code.demo.model.enums.CollaboratorStatus;
import com.beat_code.demo.model.enums.ResourceType;

import com.beat_code.demo.service.CollaboratorService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/collaborators")
@RequiredArgsConstructor
public class CollaboratorController {

    private final CollaboratorService collaboratorService;

    @PostMapping
    public ResponseEntity<CollaboratorResponseDto> addCollaborator(@RequestBody CollaboratorRequestDto collaboratorRequestDto) {
        CollaboratorResponseDto response = collaboratorService.addCollaborator(collaboratorRequestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CollaboratorResponseDto>> getCollaborators(
            @RequestParam(required = false) ResourceType resourceType,
            @RequestParam(required = false) Long problemId,
            @RequestParam(required = false) Long contestId
    ) {
        List<CollaboratorResponseDto> result =
                collaboratorService.getAllCollaborators(resourceType, problemId, contestId);

        if (result == null || result.isEmpty()) {
            return ResponseEntity.ok(List.of());
        }

        return ResponseEntity.ok(result);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CollaboratorResponseDto> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        CollaboratorStatus status =
                CollaboratorStatus.valueOf(body.get("status").toUpperCase());

        CollaboratorResponseDto updated =
                collaboratorService.updateStatus(id, status);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCollaborator(
            @PathVariable Long id
    ) {
        collaboratorService.removeCollaborator(id);
        return ResponseEntity.noContent().build();
    }

}