package com.beat_code.demo.service.impl;

import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestRequestDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestResponseDto;
import com.beat_code.demo.dto.massAccountCreationRequestDTOs.MassAccountCreationRequestStatusUpdateRequestDto;

import com.beat_code.demo.exception.customExceptions.notFoundExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.MassAccountCreationRequestNotFoundException;

import com.beat_code.demo.model.Contest;
import com.beat_code.demo.model.MassAccountCreationRequest;
import com.beat_code.demo.model.User;
import com.beat_code.demo.model.enums.AccountStatus;
import com.beat_code.demo.model.enums.RequestStatus;

import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.MassAccountCreationRequestRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.EmailService;
import com.beat_code.demo.service.MassAccountCreationRequestService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MassAccountCreationRequestServiceImpl implements MassAccountCreationRequestService {

    private final MassAccountCreationRequestRepository massAccountCreationRequestRepository;
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    @Override
    public MassAccountCreationRequestResponseDto createRequest(
            MassAccountCreationRequestRequestDto requestDto
    ) {
        Contest contest = contestRepository.findById(requestDto.getContestId())
                .orElseThrow(
                        () -> new ContestNotFoundException(
                                requestDto.getContestId()
                        )
                );

        MassAccountCreationRequest request = new MassAccountCreationRequest();
        request.setContest(contest);
        request.setRequestLetter(requestDto.getRequestLetter());
        request.setRequiredAccounts(requestDto.getRequiredAccounts());
        request.setCsv(requestDto.getCsv());
        request.setRequestStatus(RequestStatus.PENDING);

        MassAccountCreationRequest saved = massAccountCreationRequestRepository.save(request);

        return MassAccountCreationRequestResponseDto
                .fromMassAccountCreationRequest(saved);
    }

    @Override
    public MassAccountCreationRequestResponseDto getRequest(Long id) {
        MassAccountCreationRequest request =
                massAccountCreationRequestRepository.findById(id)
                        .orElseThrow(
                                () -> new MassAccountCreationRequestNotFoundException(id)
                        );
        return MassAccountCreationRequestResponseDto.fromMassAccountCreationRequest(request);
    }

    @Override
    public List<MassAccountCreationRequestResponseDto> allRequests() {
        List<MassAccountCreationRequest> requestList =
                massAccountCreationRequestRepository.findAll();
        return requestList
                .stream()
                .map(MassAccountCreationRequestResponseDto::fromMassAccountCreationRequest)
                .toList();
    }

    @Transactional
    @Override
    public MassAccountCreationRequestResponseDto updateRequestStatus(
            Long id,
            MassAccountCreationRequestStatusUpdateRequestDto requestDto
    ) {
        MassAccountCreationRequest request =
                massAccountCreationRequestRepository.findById(id)
                        .orElseThrow(
                                () -> new MassAccountCreationRequestNotFoundException(id)
                        );
//
//        if (requestDto.getRequestStatus() == RequestStatus.ACCEPTED) {
//            try {
//                String csv = request.getCsv();
//
//                List<User> users = new ArrayList<>();
//
//                for (String line : csv.split("\n")) {
//                    String[] u = line.split(",");
//
//                    User user = User.builder()
//                            .name(u[0])
//                            .handle(u[1])
//                            .email(u[2])
//                            .passwordHash(u[3])
//                            .accountStatus(AccountStatus.ACTIVE)
//                            .build();
//
//                    users.add(user);
//                }
//
//                userRepository.saveAll(users);
//            } catch (Exception e) {
//                throw new RuntimeException("Mass Account Creation Failed!");
//            }
//        }

//        request.setRequestStatus(requestDto.getRequestStatus());


        emailService.send(
                request.getContest().getHost().getEmail(),
                "Mass Account Created",
                "Your contest will be approved soon!"
        );

        request.setRequestStatus(RequestStatus.ACCEPTED);
        MassAccountCreationRequest saved = massAccountCreationRequestRepository.save(request);

        return MassAccountCreationRequestResponseDto
                .fromMassAccountCreationRequest(saved);
    }

    @Override
    public void cancelRequest(Long id) {
        if (!massAccountCreationRequestRepository.existsById(id)) {
            throw new MassAccountCreationRequestNotFoundException(id);
        }
        massAccountCreationRequestRepository.deleteById(id);
    }

    @Override
    public MassAccountCreationRequestResponseDto requestForAContest(Long contestId) {
        MassAccountCreationRequest request =
                massAccountCreationRequestRepository.findByContest_Id(contestId);
        return MassAccountCreationRequestResponseDto.fromMassAccountCreationRequest(request);
    }

}
