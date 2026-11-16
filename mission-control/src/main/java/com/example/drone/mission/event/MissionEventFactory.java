package com.example.drone.mission.event;

import com.example.drone.mission.mapper.MissionEventMapper;
import java.time.Instant;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MissionEventFactory {

  private final MissionEventMapper missionEventMapper;

  public MissionEvent newEvent(String droneId, MissionEventType eventType, String description) {
    return newEventWithId(UUID.randomUUID().toString(), droneId, eventType, description);
  }

  public MissionEvent newEventWithId(
      String eventId, String droneId, MissionEventType eventType, String description) {
    return missionEventMapper.toEvent(eventId, Instant.now(), droneId, eventType, description);
  }
}
