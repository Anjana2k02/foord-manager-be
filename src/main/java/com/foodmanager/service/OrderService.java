package com.foodmanager.service;

import com.foodmanager.dto.OrderCreateRequest;
import com.foodmanager.dto.OrderDetailResponse;
import com.foodmanager.dto.OrderItemRequest;
import com.foodmanager.dto.OrderItemResponse;
import com.foodmanager.dto.OrderRoundResponse;
import com.foodmanager.dto.OrdersByDateResponse;
import com.foodmanager.dto.SoldQtyUpdateRequest;
import java.util.List;

public interface OrderService {
  OrderDetailResponse createOrder(OrderCreateRequest request);

  List<OrdersByDateResponse> getOrdersGroupedByDate();

  OrderDetailResponse getOrderDetails(Long orderId);

  OrderRoundResponse createOrderRound(Long orderId);

  OrderItemResponse addItemToRound(Long roundId, OrderItemRequest request);

  OrderItemResponse updateSoldQty(Long itemId, SoldQtyUpdateRequest request);
}
