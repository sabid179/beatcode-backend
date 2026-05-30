package com.beat_code.demo.exception;

import com.beat_code.demo.dto.ErrorResponseDto;

import com.beat_code.demo.exception.customExceptions.alreadyExistsExceptions.*;
import com.beat_code.demo.exception.customExceptions.notFoundExceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserNotFound(UserNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ProblemNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleProblemNotFound(ProblemNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ContestNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleContestNotFound(ContestNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(CollaboratorNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleCollaboratorNotFound(CollaboratorNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ContestProblemAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> handleContestProblemAlreadyExists(ContestProblemAlreadyExistsException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                409,
                "Conflict",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponseDto);
    }

    @ExceptionHandler(ContestClarificationNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleContestClarificationNotFound(ContestClarificationNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ContestApprovalRequestNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleContestApprovalRequestNotFound(ContestApprovalRequestNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ContestInvitationNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleContestInvitationNotFoundException(ContestInvitationNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ContestParticipantNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleContestParticipantNotFoundException(ContestParticipantNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ContestProblemNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleContestProblemNotFoundException(ContestProblemNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(MassAccountCreationRequestNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleMassAccountCreationRequestNotFoundException(MassAccountCreationRequestNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(NotificationNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotificationNotFoundException(NotificationNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(NotificationReadStatusNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotificationReadStatusNotFoundException(NotificationReadStatusNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(ProfileNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleProfileNotFoundException(ProfileNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(SnippetNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleSnippetNotFoundException(SnippetNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(SubmissionNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleSubmissionNotFoundException(SubmissionNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(TestCaseNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleTestCaseNotFoundException(TestCaseNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(UpdatesPostNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUpdatesPostNotFoundException(UpdatesPostNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(UserRoleNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserRoleNotFoundException(UserRoleNotFoundException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                404,
                "Not Found",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleBadRequest(IllegalArgumentException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                400,
                "Bad Request",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDto> handleAccessDenied(AccessDeniedException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                403,
                "Forbidden",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponseDto);
    }

    @ExceptionHandler(ContestParticipantAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> handleContestParticipantAlreadyExists(ContestParticipantAlreadyExistsException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                409,
                "Conflict",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponseDto);
    }

    @ExceptionHandler(ContestInvitationAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDto> handleContestInvitationAlreadyExists(ContestInvitationAlreadyExistsException ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                409,
                "Conflict",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponseDto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGeneral(Exception ex) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                500,
                "Internal Server Error",
                "Something went wrong. Please contact support.",
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponseDto);
    }
}
