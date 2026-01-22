package com.foodmanager.dto;

import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodBeverageResponse {
  private Long id;
  private String name;
  private OffsetDateTime createdAt;
  private OffsetDateTime updatedAt;
}
