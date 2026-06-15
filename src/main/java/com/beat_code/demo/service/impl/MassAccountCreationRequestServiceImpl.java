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
import com.beat_code.demo.model.enums.AuthProvider;
import com.beat_code.demo.model.enums.RequestStatus;

import com.beat_code.demo.repository.ContestRepository;
import com.beat_code.demo.repository.MassAccountCreationRequestRepository;
import com.beat_code.demo.repository.UserRepository;

import com.beat_code.demo.service.EmailService;
import com.beat_code.demo.service.MassAccountCreationRequestService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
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

    private final PasswordEncoder passwordEncoder;

    @Override
    public MassAccountCreationRequestResponseDto createRequest(
            MassAccountCreationRequestRequestDto requestDto
    ) {
        System.out.println("=== CREATE REQUEST STARTED ===");
        System.out.println("Contest ID: " + requestDto.getContestId());
        System.out.println("CSV content length: " + (requestDto.getCsv() != null ? requestDto.getCsv().length() : 0));
        System.out.println("CSV first 100 chars: " + (requestDto.getCsv() != null ? requestDto.getCsv().substring(0, Math.min(100, requestDto.getCsv().length())) : "null"));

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
        request.setCsv(requestDto.getCsv());  // <-- Make sure this is not null
        request.setRequestStatus(RequestStatus.PENDING);

        System.out.println("CSV saved to request object: " + (request.getCsv() != null));

        // Debug: Log what's being saved
        System.out.println("Saving request with:");
        System.out.println("  - Contest: " + contest.getContestTitle());
        System.out.println("  - Required Accounts: " + requestDto.getRequiredAccounts());
        System.out.println("  - CSV length: " + (request.getCsv() != null ? request.getCsv().length() : 0));

        MassAccountCreationRequest saved = massAccountCreationRequestRepository.save(request);

        // Debug: Verify it was saved
        MassAccountCreationRequest retrieved = massAccountCreationRequestRepository.findById(saved.getId()).orElse(null);
        System.out.println("After save - CSV length in DB: " + (retrieved != null && retrieved.getCsv() != null ? retrieved.getCsv().length() : 0));

        System.out.println("=== CREATE REQUEST COMPLETED ===");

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
        System.out.println("=== UPDATE REQUEST STATUS STARTED ===");
        System.out.println("Request ID: " + id);
        System.out.println("New Status: " + requestDto.getRequestStatus());

        MassAccountCreationRequest request =
                massAccountCreationRequestRepository.findById(id)
                        .orElseThrow(
                                () -> new MassAccountCreationRequestNotFoundException(id)
                        );

        System.out.println("Found request for contest: " + request.getContest().getContestTitle());
        System.out.println("Current request status: " + request.getRequestStatus());

        if (requestDto.getRequestStatus() == RequestStatus.ACCEPTED) {
            System.out.println("Processing ACCEPTED status...");
            try {
                String csv = request.getCsv();
                System.out.println("CSV content length: " + (csv != null ? csv.length() : 0));

                if (csv == null || csv.trim().isEmpty()) {
                    System.out.println("ERROR: CSV data is empty");
                    throw new RuntimeException("CSV data is empty");
                }

                System.out.println("Raw CSV content:");
                System.out.println("----------------------------------------");
                System.out.println(csv);
                System.out.println("----------------------------------------");

                List<User> users = new ArrayList<>();
                String[] lines = csv.split("\\r?\\n");
                System.out.println("Total lines in CSV: " + lines.length);

                // Check for header row
                int startLine = 0;
                if (lines.length > 0 && (lines[0].toLowerCase().contains("name") ||
                        lines[0].toLowerCase().contains("handle") ||
                        lines[0].toLowerCase().contains("email"))) {
                    startLine = 1;
                    System.out.println("Header row detected. Starting from line: " + startLine);
                    System.out.println("Header: " + lines[0]);
                } else {
                    System.out.println("No header row detected. Starting from line: 0");
                }

                for (int i = startLine; i < lines.length; i++) {
                    String line = lines[i].trim();
                    System.out.println("\n--- Processing line " + (i + 1) + " ---");
                    System.out.println("Raw line: \"" + line + "\"");

                    if (line.isEmpty()) {
                        System.out.println("Line is empty, skipping...");
                        continue;
                    }

                    String[] u = parseCsvLine(line);
                    System.out.println("Parsed " + u.length + " columns: " + String.join(", ", u));

                    if (u.length < 4) {
                        System.err.println("ERROR: Invalid CSV format at line " + (i + 1));
                        throw new RuntimeException("Invalid CSV format at line " + (i + 1) +
                                ". Expected 4 columns: name, handle, email, password. Found " + u.length + " columns");
                    }

                    // Validate name
                    if (u[0].trim().isEmpty()) {
                        System.err.println("ERROR: Name empty at line " + (i + 1));
                        throw new RuntimeException("Name cannot be empty at line " + (i + 1));
                    }
                    System.out.println("Name: " + u[0].trim());

                    // Validate handle
                    String handle = u[1].trim();
                    if (handle.isEmpty()) {
                        System.err.println("ERROR: Handle empty at line " + (i + 1));
                        throw new RuntimeException("Handle cannot be empty at line " + (i + 1));
                    }
                    if (!handle.matches("^[a-zA-Z0-9_]{3,20}$")) {
                        System.err.println("ERROR: Invalid handle format at line " + (i + 1));
                        throw new RuntimeException("Invalid handle format at line " + (i + 1) +
                                ". Handle must be 3-20 characters long and can only contain letters, numbers, and underscore");
                    }
                    System.out.println("Handle: " + handle);

                    // Validate email
                    String email = u[2].trim();
                    if (email.isEmpty()) {
                        System.err.println("ERROR: Email empty at line " + (i + 1));
                        throw new RuntimeException("Email cannot be empty at line " + (i + 1));
                    }
                    if (!isValidEmail(email)) {
                        System.err.println("ERROR: Invalid email format at line " + (i + 1));
                        throw new RuntimeException("Invalid email format at line " + (i + 1) + ": " + email);
                    }
                    System.out.println("Email: " + email);

                    // Validate password
                    String password = u[3].trim();
                    if (password.isEmpty()) {
                        System.err.println("ERROR: Password empty at line " + (i + 1));
                        throw new RuntimeException("Password cannot be empty at line " + (i + 1));
                    }
                    if (password.length() < 6) {
                        System.err.println("ERROR: Password too short at line " + (i + 1));
                        throw new RuntimeException("Password must be at least 6 characters at line " + (i + 1));
                    }
                    System.out.println("Password: [HIDDEN] (length: " + password.length() + ")");

                    // Check if user already exists
                    if (userRepository.existsByEmail(email)) {
                        System.err.println("ERROR: Email already exists: " + email);
                        throw new RuntimeException("User with email already exists: " + email);
                    }
                    if (userRepository.existsByHandle(handle)) {
                        System.err.println("ERROR: Handle already exists: " + handle);
                        throw new RuntimeException("User with handle already exists: " + handle);
                    }

                    System.out.println("✓ All validations passed for line " + (i + 1));

                    User user = User.builder()
                            .name(u[0].trim())
                            .handle(handle)
                            .email(email)
                            .passwordHash(passwordEncoder.encode(password))
                            .accountStatus(AccountStatus.ACTIVE)
                            .authProvider(AuthProvider.LOCAL)
                            .build();

                    users.add(user);
                }

                System.out.println("\n=== SUMMARY ===");
                System.out.println("Total users to create: " + users.size());

                if (users.isEmpty()) {
                    System.err.println("ERROR: No valid users found in CSV");
                    throw new RuntimeException("No valid users found in CSV");
                }

                // Save all users
                System.out.println("Saving users to database...");
                userRepository.saveAll(users);
                System.out.println("✓ Users saved successfully!");

                // Send success email
                String emailBody = String.format(
                        "Mass account creation completed successfully!\n\n" +
                                "Created %d accounts for contest: %s\n\n" +
                                "Account Details:\n" +
                                "----------------------------------------\n" +
                                "Total Users Created: %d\n" +
                                "Contest: %s\n" +
                                "Status: ACCEPTED\n" +
                                "----------------------------------------\n\n" +
                                "Please review the accounts and proceed with the contest approval.\n\n" +
                                "User List:\n" +
                                "----------------------------------------\n%s",
                        users.size(),
                        request.getContest().getContestTitle(),
                        users.size(),
                        request.getContest().getContestTitle(),
                        getFormattedUserList(users)
                );

                System.out.println("Sending success email to: " + request.getContest().getHost().getEmail());
                emailService.send(
                        request.getContest().getHost().getEmail(),
                        "Mass Accounts Created Successfully for " + request.getContest().getContestTitle(),
                        emailBody
                );
                System.out.println("✓ Success email sent!");

                // Set status to ACCEPTED only after all processing succeeds
                request.setRequestStatus(RequestStatus.ACCEPTED);
                System.out.println("Request status updated to: ACCEPTED");

            } catch (Exception e) {
                System.err.println("=== ERROR OCCURRED ===");
                System.err.println("Error message: " + e.getMessage());
                e.printStackTrace();

                // Set status to DENIED on failure
                request.setRequestStatus(RequestStatus.DENIED);
                System.out.println("Request status updated to: DENIED");

                // Send failure email
                String errorEmailBody = String.format(
                        "Mass account creation FAILED!\n\n" +
                                "Contest: %s\n" +
                                "Error: %s\n\n" +
                                "Please check the CSV file format and try again.\n\n" +
                                "Expected CSV format:\n" +
                                "Name,Handle,Email,Password\n" +
                                "John Doe,johndoe,john@example.com,password123\n\n" +
                                "Received CSV:\n" +
                                "----------------------------------------\n%s",
                        request.getContest().getContestTitle(),
                        e.getMessage(),
                        request.getCsv()
                );

                System.out.println("Sending failure email to: " + request.getContest().getHost().getEmail());
                emailService.send(
                        request.getContest().getHost().getEmail(),
                        "Mass Account Creation Failed - " + request.getContest().getContestTitle(),
                        errorEmailBody
                );
                System.out.println("✓ Failure email sent!");

                throw new RuntimeException("Mass Account Creation Failed: " + e.getMessage(), e);
            }
        } else {
            System.out.println("Processing non-ACCEPTED status: " + requestDto.getRequestStatus());
            request.setRequestStatus(requestDto.getRequestStatus());
            System.out.println("Request status updated to: " + requestDto.getRequestStatus());
        }

        System.out.println("Saving request to database...");
        MassAccountCreationRequest saved = massAccountCreationRequestRepository.save(request);
        System.out.println("✓ Request saved successfully!");

        System.out.println("=== UPDATE REQUEST STATUS COMPLETED ===");

        return MassAccountCreationRequestResponseDto
                .fromMassAccountCreationRequest(saved);
    }

    // Helper method to format user list for email
    private String getFormattedUserList(List<User> users) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            sb.append(String.format("%d. %s (%s) - %s\n",
                    i + 1,
                    user.getName(),
                    user.getHandle(),
                    user.getEmail()
            ));
        }
        return sb.toString();
    }

    private String[] parseCsvLine(String line) {
        List<String> values = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder currentValue = new StringBuilder();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(currentValue.toString().trim());
                currentValue = new StringBuilder();
            } else {
                currentValue.append(c);
            }
        }
        values.add(currentValue.toString().trim());

        return values.toArray(new String[0]);
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email != null && email.matches(emailRegex);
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
