package com.foodmanager.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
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
public class OrderDetailResponse {
  private Long id;
  private Long shopId;
  private String shopName;
  private LocalDate orderDate;
  private BigDecimal totalAmount;
  private OffsetDateTime createdAt;
  private OffsetDateTime updatedAt;
  private List<OrderRoundResponse> rounds;
}
