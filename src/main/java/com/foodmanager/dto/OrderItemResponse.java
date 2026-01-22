package com.foodmanager.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponse {
  private Long id;
  private Long orderRoundId;
  private Long foodBeverageId;
  private String foodBeverageName;
  private Integer quantity;
  private Integer soldQty;
  private BigDecimal price;
  private BigDecimal totalAmount;
  private OffsetDateTime createdAt;
  private OffsetDateTime updatedAt;
}
