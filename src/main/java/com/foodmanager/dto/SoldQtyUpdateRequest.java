package com.foodmanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SoldQtyUpdateRequest {
  @NotNull(message = "Sold quantity is required")
  @Min(value = 0, message = "Sold quantity must be non-negative")
  private Integer soldQty;
}
