package com.example.drone.mission.worker;

import com.example.drone.common.workflow.JobRetryPolicy;
import com.example.drone.mission.model.DroneReleaseCommand;
import com.example.drone.mission.service.DroneReleaseService;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DroneReleaseWorker {

  private final DroneReleaseService droneReleaseService;

    public void handle(JobClient client, ActivatedJob job) {
        try {
      DroneReleaseCommand command = job.getVariablesAsType(DroneReleaseCommand.class);
      var result = droneReleaseService.release(job.getProcessInstanceKey(), command);
      client.newCompleteCommand(job.getKey()).variables(result).send().join();
        } catch (Exception exception) {
            log.error("Drone release failed for job {}", job.getKey(), exception);
            client.newFailCommand(job.getKey())
                    .retries(JobRetryPolicy.retriesAfterFailure(job.getRetries()))
                    .retryBackoff(JobRetryPolicy.retryBackoff())
                    .errorMessage(JobRetryPolicy.errorMessage(exception))
                    .send()
                    .join();
        }
    }
}
