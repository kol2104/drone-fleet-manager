package com.example.drone.registry.domain;

public class InvalidDroneRequestException extends RuntimeException {

  public InvalidDroneRequestException(String message) {
    super(message);
  }
}
