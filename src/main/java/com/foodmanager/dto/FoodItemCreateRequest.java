package com.foodmanager.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FoodItemCreateRequest {
  @NotBlank
  @Size(max = 120)
  String name;

  @NotNull
  @Min(0)
  @Max(100000)
  Integer calories;

  @NotNull
  @Positive
  Integer quantity;

  LocalDate expiryDate;
}
