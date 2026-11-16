package com.example.drone.registry.domain;

public class DroneNotFoundException extends RuntimeException {

  public DroneNotFoundException(String message) {
    super(message);
  }
}
