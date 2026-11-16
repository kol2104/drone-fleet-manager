package com.example.drone.registry.controller;

import com.example.drone.registry.domain.DroneConflictException;
import com.example.drone.registry.domain.DroneNotFoundException;
import com.example.drone.registry.domain.InvalidDroneRequestException;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DroneExceptionHandler {

  @ExceptionHandler(DroneNotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(DroneNotFoundException exception) {
    return error(HttpStatus.NOT_FOUND, "DRONE_NOT_FOUND", exception.getMessage());
  }

  @ExceptionHandler(DroneConflictException.class)
  public ResponseEntity<Map<String, String>> handleConflict(DroneConflictException exception) {
    return error(HttpStatus.CONFLICT, "DRONE_CONFLICT", exception.getMessage());
  }

  @ExceptionHandler(InvalidDroneRequestException.class)
  public ResponseEntity<Map<String, String>> handleInvalidRequest(
      InvalidDroneRequestException exception) {
    return error(HttpStatus.BAD_REQUEST, "BAD_REQUEST", exception.getMessage());
  }

  private ResponseEntity<Map<String, String>> error(
      HttpStatus status, String code, String message) {
    return ResponseEntity.status(status)
        .body(
            Map.of(
                "error", code,
                "message", message));
  }
}
