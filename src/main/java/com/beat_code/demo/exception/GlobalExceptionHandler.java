package com.beat_code.demo.exception;

import com.beat_code.demo.dto.ErrorResponseDto;

import com.beat_code.demo.exception.customExceptions.CollaboratorNotFoundException;
import com.beat_code.demo.exception.customExceptions.ContestNotFoundException;
import com.beat_code.demo.exception.customExceptions.ContestProblemAlreadyExistsException;
import com.beat_code.demo.exception.customExceptions.ProblemNotFoundException;

import com.beat_code.demo.exception.customExceptions.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleProblemNotFound(UserNotFoundException ex) {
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
    public ResponseEntity<ErrorResponseDto> handleProblemNotFound(CollaboratorNotFoundException ex) {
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
