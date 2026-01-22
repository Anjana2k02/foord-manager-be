package com.foodmanager.controllers;

import com.foodmanager.dto.OrderCreateRequest;
import com.foodmanager.dto.OrderDetailResponse;
import com.foodmanager.dto.OrderItemRequest;
import com.foodmanager.dto.OrderItemResponse;
import com.foodmanager.dto.OrderRoundResponse;
import com.foodmanager.dto.OrdersByDateResponse;
import com.foodmanager.dto.SoldQtyUpdateRequest;
import com.foodmanager.service.OrderService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService orderService;

  // ==================== Orders ====================

  @PostMapping("/orders")
  public ResponseEntity<OrderDetailResponse> createOrder(
      @Valid @RequestBody OrderCreateRequest request) {
    OrderDetailResponse response = orderService.createOrder(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/orders")
  public ResponseEntity<List<OrdersByDateResponse>> getOrdersGroupedByDate() {
    return ResponseEntity.ok(orderService.getOrdersGroupedByDate());
  }

  @GetMapping("/orders/{orderId}")
  public ResponseEntity<OrderDetailResponse> getOrderDetails(@PathVariable Long orderId) {
    return ResponseEntity.ok(orderService.getOrderDetails(orderId));
  }

  // ==================== Order Rounds ====================

  @PostMapping("/orders/{orderId}/rounds")
  public ResponseEntity<OrderRoundResponse> createOrderRound(@PathVariable Long orderId) {
    OrderRoundResponse response = orderService.createOrderRound(orderId);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  // ==================== Order Items ====================

  @PostMapping("/order-rounds/{roundId}/items")
  public ResponseEntity<OrderItemResponse> addItemToRound(
      @PathVariable Long roundId, @Valid @RequestBody OrderItemRequest request) {
    OrderItemResponse response = orderService.addItemToRound(roundId, request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @PatchMapping("/order-items/{itemId}/sold-qty")
  public ResponseEntity<OrderItemResponse> updateSoldQty(
      @PathVariable Long itemId, @Valid @RequestBody SoldQtyUpdateRequest request) {
    return ResponseEntity.ok(orderService.updateSoldQty(itemId, request));
  }
}
