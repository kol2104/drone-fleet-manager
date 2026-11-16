package com.example.drone.mission.config;

import io.camunda.zeebe.client.ZeebeClient;
import java.net.URI;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class ZeebeClientConfig {

    @Value("${zeebe.client.broker.gateway-address}")
    private String gatewayAddress;

  @Value("${zeebe.client.worker.execution-threads}")
  private int workerExecutionThreads;

  @Value("${zeebe.client.worker.max-jobs-active}")
  private int workerMaxJobsActive;

    @Bean
    public ZeebeClient zeebeClient() {
        log.info("Connecting to Zeebe broker at {}", gatewayAddress);

    return ZeebeClient.newClientBuilder()
        .grpcAddress(URI.create("http://" + gatewayAddress))
        .numJobWorkerExecutionThreads(workerExecutionThreads)
        .defaultJobWorkerMaxJobsActive(workerMaxJobsActive)
        .usePlaintext()
        .build();
    }
}
