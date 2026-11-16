package com.example.drone.common.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WaypointDto {
  @NotNull @Positive private Integer sequence;

  @NotNull
  @DecimalMin("-90.0")
  @DecimalMax("90.0")
  private Double latitude;

  @NotNull
  @DecimalMin("-180.0")
  @DecimalMax("180.0")
  private Double longitude;

  @NotNull @PositiveOrZero private Double altitude;

  @NotNull @PositiveOrZero private Integer dwellTimeSeconds;
}
