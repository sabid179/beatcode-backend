package com.beat_code.demo.controller;

import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestRequestDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestResponseDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestStatusUpdateRequestDto;

import com.beat_code.demo.service.MassAccountCreationRequestService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mass-account-requests")
@RequiredArgsConstructor
public class MassAccountCreationRequestController {

    private final MassAccountCreationRequestService massAccountCreationRequestService;

    @GetMapping
    public ResponseEntity<List<MassAccountCreationRequestResponseDto>> getAllRequests() {
        List<MassAccountCreationRequestResponseDto> responseDtoList
                = massAccountCreationRequestService.allRequests();
        return ResponseEntity.ok(responseDtoList);
    }

    @PostMapping
    public ResponseEntity<MassAccountCreationRequestResponseDto> createMassAccountCreationRequest(
            @RequestBody MassAccountCreationRequestRequestDto massAccountCreationRequestRequestDto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                massAccountCreationRequestService.createRequest(
                        massAccountCreationRequestRequestDto
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<MassAccountCreationRequestResponseDto> getASingleRequest(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                massAccountCreationRequestService.getRequest(id)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MassAccountCreationRequestResponseDto> updateMassAccountCreationRequestStatus(
            @PathVariable Long id,
            @RequestBody MassAccountCreationRequestStatusUpdateRequestDto
                    massAccountCreationRequestStatusUpdateRequestDto
    ) {
        return ResponseEntity.ok(
                massAccountCreationRequestService.updateRequestStatus(
                        id,
                        massAccountCreationRequestStatusUpdateRequestDto
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMassAccountCreationRequest(
            @PathVariable Long id
    ) {
        massAccountCreationRequestService.cancelRequest(id);
        return ResponseEntity.noContent().build();
    }

}
