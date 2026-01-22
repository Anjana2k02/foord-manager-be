package com.foodmanager.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdersByDateResponse {
  private LocalDate orderDate;
  private BigDecimal dailyTotal;
  private List<OrderResponse> orders;
}
