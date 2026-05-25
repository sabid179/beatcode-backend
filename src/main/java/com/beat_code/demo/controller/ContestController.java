package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestDTOs.ContestRequestDto;
import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import com.beat_code.demo.service.ContestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contests")
public class ContestController {
    
    private final ContestService contestService;

    public ContestController(ContestService contestService) {
        this.contestService = contestService;
    }
    
    @GetMapping
    public ResponseEntity<List<ContestResponseDto>> getAllContests() {
        List<ContestResponseDto> contests = contestService.getAllContests();
        return ResponseEntity.ok(contests);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ContestResponseDto> getContestById(@PathVariable Long id) {
        ContestResponseDto contest = contestService.getContestById(id);
        return ResponseEntity.ok(contest);
    }
    
    @PostMapping
    public ResponseEntity<ContestResponseDto> createContest(@RequestBody ContestRequestDto contestRequestDto) {
        ContestResponseDto createdContest = contestService.createContest(contestRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdContest);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<ContestResponseDto> updateContest(
            @PathVariable Long id,
            @RequestBody ContestRequestDto contestRequestDto) {
        ContestResponseDto updatedContest = contestService.updateContest(id, contestRequestDto);
        return ResponseEntity.ok(updatedContest);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContest(@PathVariable Long id) {
        contestService.deleteContest(id);
        return ResponseEntity.noContent().build();
    }
}
