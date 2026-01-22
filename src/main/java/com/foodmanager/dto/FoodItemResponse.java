package com.foodmanager.dto;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FoodItemResponse {
  Long id;
  String name;
  Integer calories;
  Integer quantity;
  LocalDate expiryDate;
}
