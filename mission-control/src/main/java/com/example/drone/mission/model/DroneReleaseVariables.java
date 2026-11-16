package com.example.drone.mission.model;

public record DroneReleaseVariables(
    boolean droneReleased,
    String flightStatus,
    String flightFailureReason,
    Double finalBatteryPercentage,
    Long distanceTraveledMeters,
    Long flightDurationSeconds) {}
