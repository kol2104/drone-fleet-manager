package com.example.drone.mission.service;

import com.example.drone.common.enums.DroneFlightStatus;
import com.example.drone.mission.client.DeviceRegistryClient;
import com.example.drone.mission.event.MissionEventType;
import com.example.drone.mission.model.DroneReleaseCommand;
import com.example.drone.mission.model.DroneReleaseVariables;
import java.util.Objects;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DroneReleaseService {

  private static final String PENDING_STATUS = "PENDING";

  private final DroneEventLoggingService eventLoggingService;
  private final DeviceRegistryClient deviceRegistryClient;

  public DroneReleaseVariables release(long processInstanceKey, DroneReleaseCommand command) {
    validate(command);

    String droneId = command.droneId();
    String missionId = Long.toString(processInstanceKey);
    DroneFlightStatus flightStatus =
        PENDING_STATUS.equals(command.flightStatus())
            ? DroneFlightStatus.TIMED_OUT
            : DroneFlightStatus.valueOf(command.flightStatus());
    boolean identityMismatch =
        flightStatus != DroneFlightStatus.TIMED_OUT && !droneId.equals(command.reportedDroneId());
    String failureReason = command.flightFailureReason();
    Double batteryPercentage = command.finalBatteryPercentage();

    if (identityMismatch) {
      flightStatus = DroneFlightStatus.FAILED;
      batteryPercentage = null;
      failureReason = "Drone result identity does not match the reserved drone";
    } else if (flightStatus == DroneFlightStatus.TIMED_OUT) {
      failureReason = "Drone did not report a flight result before the BPMN timeout";
    }

    MissionEventType flightEventType =
        flightStatus == DroneFlightStatus.COMPLETED
            ? MissionEventType.FLIGHT_COMPLETED
            : MissionEventType.FLIGHT_FAILED;
    String flightDescription =
        flightStatus == DroneFlightStatus.COMPLETED
            ? "Drone reported flight completion with battery " + batteryPercentage + "%"
            : Objects.toString(failureReason, "Drone reported flight failure");
    eventLoggingService.logEvent(
        "flight-result-" + missionId, droneId, flightEventType, flightDescription);

    var releasedDrone =
        deviceRegistryClient.releaseDrone(
            UUID.fromString(droneId), missionId, flightStatus, batteryPercentage);
    eventLoggingService.logEvent(
        "drone-release-" + missionId,
        droneId,
        MissionEventType.DRONE_RELEASED,
        "Drone reservation released; Registry status=" + releasedDrone.getStatus());

    return new DroneReleaseVariables(
        true,
        flightStatus.name(),
        failureReason,
        identityMismatch ? null : command.finalBatteryPercentage(),
        identityMismatch ? null : command.distanceTraveledMeters(),
        identityMismatch ? null : command.flightDurationSeconds());
  }

  private void validate(DroneReleaseCommand command) {
    if (command == null || command.droneId() == null || command.droneId().isBlank()) {
      throw new IllegalArgumentException("Drone release requires a droneId");
    }
    if (command.flightStatus() == null || command.flightStatus().isBlank()) {
      throw new IllegalArgumentException("Drone release requires a flight status");
    }
  }
}
