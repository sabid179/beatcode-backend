package com.beat_code.demo.controller;

import com.beat_code.demo.dto.CollaboratorDto;
import com.beat_code.demo.model.Collaborator;
import com.beat_code.demo.model.enums.ResourceType;
import com.beat_code.demo.service.CollaboratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/collaborators")
public class CollaboratorController {

    private final CollaboratorService collaboratorService;

    public CollaboratorController(CollaboratorService collaboratorService) {
        this.collaboratorService = collaboratorService;
    }

    @PostMapping
    public ResponseEntity<CollaboratorDto> addCollaborator(@RequestBody CollaboratorDto collaboratorDto) {
        CollaboratorDto response = collaboratorService.addCollaborator(collaboratorDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Collaborator>> getCollaborators(
            @RequestParam(required = false) ResourceType resourceType,
            @RequestParam(required = false) Integer problemId,
            @RequestParam(required = false) Integer contestId
    ) {
        List<Collaborator> result =
                collaboratorService.getAllCollaborators(resourceType, problemId, contestId);
        return ResponseEntity.ok(result);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Collaborator> updateStatus(
            @PathVariable Integer id,
            @RequestBody Map<String, String> body) {
        Collaborator updated = collaboratorService.updateStatus(
                id,
                body.get("status")
        );
        return ResponseEntity.ok(updated);
    }
}