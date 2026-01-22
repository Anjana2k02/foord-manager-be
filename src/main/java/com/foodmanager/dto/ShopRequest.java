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
public class ShopRequest {
  @NotBlank(message = "Shop name is required")
  @Size(max = 255, message = "Shop name must not exceed 255 characters")
  private String name;
}
