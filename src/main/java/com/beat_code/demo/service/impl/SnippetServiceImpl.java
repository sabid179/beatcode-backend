package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.snippetDTOs.SnippetRequestDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetResponseDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetUpdateRequestDto;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.SnippetNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.UserNotFoundException;
import com.beat_code.demo.model.Snippet;
import com.beat_code.demo.model.User;
import com.beat_code.demo.repository.SnippetRepository;
import com.beat_code.demo.repository.UserRepository;
import com.beat_code.demo.service.SnippetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SnippetServiceImpl implements SnippetService {

    private final SnippetRepository snippetRepository;
    private final UserRepository userRepository;

    @Override
    public SnippetResponseDto createSnippet(SnippetRequestDto snippetRequestDto) {
        User owner = userRepository.findById(snippetRequestDto.getOwnerId())
                .orElseThrow(
                        () -> new UserNotFoundException(snippetRequestDto.getOwnerId())
                );

        Snippet snippet = new Snippet();

        snippet.setOwner(owner);
        snippet.setSnippetTitle(snippetRequestDto.getSnippetTitle());
        snippet.setLanguageCode(snippetRequestDto.getLanguageCode());
        snippet.setSnippetCode(snippetRequestDto.getSnippetCode());

        Snippet saved = snippetRepository.save(snippet);
        return SnippetResponseDto.fromSnippet(saved);
    }

    @Override
    public SnippetResponseDto getSnippet(Long id) {
        Snippet snippet = snippetRepository.findById(id)
                .orElseThrow(
                        () -> new SnippetNotFoundException(id)
                );
        return SnippetResponseDto.fromSnippet(snippet);
    }

    @Override
    public List<SnippetResponseDto> getAllSnippetsOfAUser(Long userId) {
        List<Snippet> snippetList = snippetRepository.findByOwner_Id(userId);
        return snippetList
                .stream()
                .map(SnippetResponseDto::fromSnippet)
                .toList();
    }

    @Override
    public SnippetResponseDto updateSnippet(Long id, SnippetUpdateRequestDto snippetUpdateRequestDto) {
        Snippet snippet = snippetRepository.findById(id)
                .orElseThrow(
                        () -> new SnippetNotFoundException(id)
                );

        if (snippetUpdateRequestDto.getSnippetTitle() != null) {
            snippet.setSnippetTitle(snippetUpdateRequestDto.getSnippetTitle());
        }

        if (snippetUpdateRequestDto.getLanguageCode() != null) {
            snippet.setLanguageCode(snippetUpdateRequestDto.getLanguageCode());
        }

        if (snippetUpdateRequestDto.getSnippetCode() != null) {
            snippet.setSnippetCode(snippetUpdateRequestDto.getSnippetCode());
        }

        Snippet updatedSnippet = snippetRepository.save(snippet);
        return  SnippetResponseDto.fromSnippet(updatedSnippet);
    }

    @Override
    public void deleteSnippet(Long id) {
        if (!snippetRepository.existsById(id)) {
            throw new SnippetNotFoundException(id);
        }
        snippetRepository.deleteById(id);
    }
}
