package com.foodmanager.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRoundResponse {
  private Long id;
  private Long orderId;
  private Integer roundNumber;
  private BigDecimal totalAmount;
  private OffsetDateTime createdAt;
  private OffsetDateTime updatedAt;
  private List<OrderItemResponse> items;
}
