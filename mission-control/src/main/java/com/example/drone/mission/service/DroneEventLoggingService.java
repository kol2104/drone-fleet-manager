package com.example.drone.mission.service;

import com.example.drone.mission.event.MissionEventFactory;
import com.example.drone.mission.event.MissionEventRepository;
import com.example.drone.mission.event.MissionEventType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DroneEventLoggingService {

    private final MissionEventRepository missionEventRepository;
  private final MissionEventFactory missionEventFactory;

    public String logEvent(String droneId, MissionEventType eventType, String description) {
    var event = missionEventFactory.newEvent(droneId, eventType, description);
        missionEventRepository.save(event);
        log.info("Mission event stored: type={}, droneId={}", eventType.name(), droneId);
        return event.getEventId();
    }

    public String logEvent(
            String eventId,
            String droneId,
            MissionEventType eventType,
            String description) {
    var event = missionEventFactory.newEventWithId(eventId, droneId, eventType, description);
        missionEventRepository.save(event);
        log.info("Mission event stored: type={}, droneId={}, eventId={}",
                eventType.name(), droneId, event.getEventId());
        return event.getEventId();
    }
}
