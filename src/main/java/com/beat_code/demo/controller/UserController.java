package com.beat_code.demo.controller;

import com.beat_code.demo.dto.contestInvitationDTOs.ContestInvitationResponseDto;
import com.beat_code.demo.dto.notificationDTOs.NotificationResponseDto;
import com.beat_code.demo.dto.notificationReadStatusDTOs.NotificationReadStatusResponseDto;
import com.beat_code.demo.dto.snippetDTOs.SnippetResponseDto;
import com.beat_code.demo.dto.submissionDTOs.SubmissionResponseDto;
import com.beat_code.demo.dto.userDTOs.UserRequestDto;
import com.beat_code.demo.dto.userDTOs.UserResponseDto;

import com.beat_code.demo.dto.userRoleDTOs.UserRoleResponseDto;
import com.beat_code.demo.service.*;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final SnippetService snippetService;
    private final SubmissionService submissionService;
    private final com.beat_code.demo.service.NotificationService notificationService;
    private final ContestInvitationService contestInvitationService;
    private final UserRoleService userRoleService;
    private final NotificationReadStatusService notificationReadStatusService;

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getTotalUsersCount() {
        return ResponseEntity.ok(Map.of("userCount", userService.countUsers()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @RequestBody UserRequestDto userRequestDto
    ) {
        return ResponseEntity.ok(userService.updateUser(id, userRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        System.out.println("reached");

        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/submissions")
    public ResponseEntity<List<SubmissionResponseDto>> getAllSubmissionsOfAUser(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(submissionService.getAllSubmissionsOfAUser(id));
    }

    @GetMapping("/{id}/notifications")
    public ResponseEntity<List<NotificationResponseDto>> getAllNotificationsOfAUser(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(notificationService.getAllNotificationsOfAUser(id));
    }

    @GetMapping("/{id}/snippets")
    public ResponseEntity<List<SnippetResponseDto>> getAllSnippetsOfAUser(
            @PathVariable Long id
    ) {
        List<SnippetResponseDto> snippetResponseDtoList = snippetService.getAllSnippetsOfAUser(id);
        return ResponseEntity.ok(snippetResponseDtoList);
    }

    @GetMapping("{id}/invitations")
    public ResponseEntity<List<ContestInvitationResponseDto>> getUserInvitations(
            @PathVariable Long id
    ) {
        List<ContestInvitationResponseDto> invitations =
                contestInvitationService.getUserInvitations(id);
        return ResponseEntity.ok(invitations);
    }

    @GetMapping("/{id}/role")
    public ResponseEntity<UserRoleResponseDto> getUserRole(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(userRoleService.getUserRole(id));
    }

    @PatchMapping("/{id}/role/admin")
    public ResponseEntity<UserRoleResponseDto> makeAdmin(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(userRoleService.makeAdmin(id));
    }

    @PatchMapping("/{id}/role/general")
    public ResponseEntity<UserRoleResponseDto> makeGeneralUser(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(userRoleService.makeGeneralUser(id));
    }

    @PatchMapping("/{userId}/notifications/{notificationId}/status/read")
    public ResponseEntity<NotificationReadStatusResponseDto> readNotification(
            @PathVariable Long userId,
            @PathVariable Long notificationId
    ) {
        return ResponseEntity.ok(
                notificationReadStatusService.readNotification(notificationId, userId)
        );
    }

    @PatchMapping("/{userId}/notifications/{notificationId}/status/unread")
    public ResponseEntity<NotificationReadStatusResponseDto> unreadNotification(
            @PathVariable Long userId,
            @PathVariable Long notificationId
    ) {
        return ResponseEntity.ok(
                notificationReadStatusService.unreadNotification(notificationId, userId)
        );
    }

    @GetMapping("/{userId}/notifications/{notificationId}/status")
    public ResponseEntity<NotificationReadStatusResponseDto> getNotificationReadStatus(
            @PathVariable Long userId,
            @PathVariable Long notificationId
    ) {
        return ResponseEntity.ok(
                notificationReadStatusService.getNotificationReadStatus(notificationId, userId)
        );
    }

}
