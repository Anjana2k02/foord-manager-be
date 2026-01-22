package com.foodmanager.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreateRequest {
  @NotNull(message = "Shop ID is required")
  private Long shopId;

  private LocalDate orderDate; // Defaults to today if not provided
}
