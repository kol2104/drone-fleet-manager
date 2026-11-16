package com.example.drone.mission.model;

public record DroneReleaseCommand(
    String droneId,
    String flightStatus,
    Double finalBatteryPercentage,
    String flightFailureReason,
    String reportedDroneId,
    Long distanceTraveledMeters,
    Long flightDurationSeconds) {}
