package com.example.drone.mission.config;

import io.camunda.zeebe.client.ZeebeClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(
    name = "mission-control.startup.enabled",
    havingValue = "true",
    matchIfMissing = true)
@Slf4j
public class MissionProcessDeploymentConfiguration {

  @Bean
  public ApplicationRunner deployMissionProcess(ZeebeClient zeebeClient) {
    return arguments -> deployProcessDefinition(zeebeClient);
  }

  private void deployProcessDefinition(ZeebeClient zeebeClient) {
    final int maxAttempts = 24;
    final long retryDelayMs = 5000;

    for (int attempt = 1; attempt <= maxAttempts; attempt++) {
      try {
        zeebeClient
            .newDeployResourceCommand()
            .addResourceFromClasspath("bpmn/drone-flight-mission.bpmn20.xml")
            .send()
            .join();
        log.info("BPMN process deployed: bpmn/drone-flight-mission.bpmn20.xml");
        return;
      } catch (Exception exception) {
        if (attempt == maxAttempts) {
          throw exception;
        }
        log.warn(
            "Zeebe deploy attempt {}/{} failed: {}", attempt, maxAttempts, exception.getMessage());
        log.warn("Retrying in {} seconds...", retryDelayMs / 1000);
        try {
          Thread.sleep(retryDelayMs);
        } catch (InterruptedException interruptedException) {
          Thread.currentThread().interrupt();
          throw new IllegalStateException(
              "Interrupted while waiting for Zeebe to become ready", interruptedException);
        }
      }
    }
  }
}
