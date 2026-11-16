package com.example.drone.registry.domain;

public class DroneConflictException extends RuntimeException {

  public DroneConflictException(String message) {
    super(message);
  }
}
