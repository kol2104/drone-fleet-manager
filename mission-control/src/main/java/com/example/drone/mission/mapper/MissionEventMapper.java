package com.example.drone.mission.mapper;

import com.example.drone.mission.event.MissionEvent;
import com.example.drone.mission.event.MissionEventType;
import java.time.Instant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface MissionEventMapper {

  @Mapping(target = "eventId", source = "eventId")
  @Mapping(target = "eventType", expression = "java(eventType.name())")
  @Mapping(target = "severity", expression = "java(eventType.getSeverity())")
  @Mapping(target = "source", constant = "MISSION_CONTROL")
  @Mapping(target = "timestamp", source = "timestamp")
  MissionEvent toEvent(
      String eventId,
      Instant timestamp,
      String droneId,
      MissionEventType eventType,
      String description);
}
