package com.foodmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodBeverageRequest {
  @NotBlank(message = "Food/beverage name is required")
  @Size(max = 255, message = "Name must not exceed 255 characters")
  private String name;
}
