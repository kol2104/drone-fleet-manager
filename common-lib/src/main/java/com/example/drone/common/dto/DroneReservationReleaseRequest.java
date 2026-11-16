package com.example.drone.common.dto;

import com.example.drone.common.enums.DroneFlightStatus;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record DroneReservationReleaseRequest(
    @NotNull DroneFlightStatus flightStatus,
    @DecimalMin("0.0") @DecimalMax("100.0") Double batteryPercentage) {}
