package com.example.drone.mission.controller;

import com.example.drone.mission.service.MissionService;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MissionExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(Map.of(
                "error", "BAD_REQUEST",
                "message", exception.getMessage()
        ));
    }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidationFailure(
      MethodArgumentNotValidException exception) {
    String message =
        exception.getBindingResult().getFieldErrors().stream()
            .map(this::formatFieldError)
            .distinct()
            .sorted()
            .collect(Collectors.joining("; "));
    return ResponseEntity.badRequest().body(Map.of("error", "BAD_REQUEST", "message", message));
  }

    @ExceptionHandler(MissionService.MissionNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            MissionService.MissionNotFoundException exception
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "error", "MISSION_NOT_FOUND",
                "message", exception.getMessage()
        ));
    }

  private String formatFieldError(FieldError error) {
    return error.getField() + ": " + Objects.toString(error.getDefaultMessage(), "invalid value");
  }
}
