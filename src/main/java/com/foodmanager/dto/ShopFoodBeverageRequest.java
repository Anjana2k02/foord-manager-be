package com.foodmanager.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShopFoodBeverageRequest {
  @NotNull(message = "Food/beverage ID is required")
  private Long foodBeverageId;

  @NotNull(message = "Price is required")
  @DecimalMin(value = "0.00", message = "Price must be non-negative")
  private BigDecimal price;
}
