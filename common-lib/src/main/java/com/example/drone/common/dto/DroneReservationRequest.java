package com.example.drone.common.dto;

import jakarta.validation.constraints.NotBlank;

public record DroneReservationRequest(@NotBlank String missionId) {}
