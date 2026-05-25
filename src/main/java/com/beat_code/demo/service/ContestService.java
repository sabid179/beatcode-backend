package com.beat_code.demo.service;

import com.beat_code.demo.dto.contestDTOs.ContestRequestDto;
import com.beat_code.demo.dto.contestDTOs.ContestResponseDto;
import java.util.List;

public interface ContestService {
    
    List<ContestResponseDto> getAllContests();
    
    ContestResponseDto getContestById(Long id);
    
    ContestResponseDto createContest(ContestRequestDto contestRequestDto);
    
    ContestResponseDto updateContest(Long id, ContestRequestDto contestRequestDto);
    
    void deleteContest(Long id);
}
