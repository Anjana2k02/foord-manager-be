package com.foodmanager.service.impl;

import com.foodmanager.dto.OrderCreateRequest;
import com.foodmanager.dto.OrderDetailResponse;
import com.foodmanager.dto.OrderItemRequest;
import com.foodmanager.dto.OrderItemResponse;
import com.foodmanager.dto.OrderResponse;
import com.foodmanager.dto.OrderRoundResponse;
import com.foodmanager.dto.OrdersByDateResponse;
import com.foodmanager.dto.SoldQtyUpdateRequest;
import com.foodmanager.entity.FoodBeverage;
import com.foodmanager.entity.Order;
import com.foodmanager.entity.OrderItem;
import com.foodmanager.entity.OrderRound;
import com.foodmanager.entity.Shop;
import com.foodmanager.exception.ResourceNotFoundException;
import com.foodmanager.repository.FoodBeverageRepository;
import com.foodmanager.repository.OrderItemRepository;
import com.foodmanager.repository.OrderRepository;
import com.foodmanager.repository.OrderRoundRepository;
import com.foodmanager.repository.ShopRepository;
import com.foodmanager.service.OrderService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

  private final OrderRepository orderRepository;
  private final OrderRoundRepository orderRoundRepository;
  private final OrderItemRepository orderItemRepository;
  private final ShopRepository shopRepository;
  private final FoodBeverageRepository foodBeverageRepository;

  @Override
  @Transactional
  public OrderDetailResponse createOrder(OrderCreateRequest request) {
    Shop shop =
        shopRepository
            .findById(request.getShopId())
            .orElseThrow(
                () -> new ResourceNotFoundException("Shop not found with id: " + request.getShopId()));

    LocalDate orderDate =
        request.getOrderDate() != null ? request.getOrderDate() : LocalDate.now();

    Order order =
        Order.builder()
            .shop(shop)
            .orderDate(orderDate)
            .totalAmount(BigDecimal.ZERO)
            .build();

    order = orderRepository.save(order);
    return mapToDetailResponse(order);
  }

  @Override
  @Transactional(readOnly = true)
  public List<OrdersByDateResponse> getOrdersGroupedByDate() {
    List<Order> orders = orderRepository.findAllOrderedByDateAndShop();

    Map<LocalDate, List<Order>> groupedByDate =
        orders.stream()
            .collect(
                Collectors.groupingBy(
                    Order::getOrderDate, LinkedHashMap::new, Collectors.toList()));

    List<OrdersByDateResponse> result = new ArrayList<>();
    for (Map.Entry<LocalDate, List<Order>> entry : groupedByDate.entrySet()) {
      List<OrderResponse> orderResponses =
          entry.getValue().stream().map(this::mapToResponse).toList();

      BigDecimal dailyTotal =
          orderResponses.stream()
              .map(OrderResponse::getTotalAmount)
              .reduce(BigDecimal.ZERO, BigDecimal::add);

      result.add(
          OrdersByDateResponse.builder()
              .orderDate(entry.getKey())
              .dailyTotal(dailyTotal)
              .orders(orderResponses)
              .build());
    }
    return result;
  }

  @Override
  @Transactional(readOnly = true)
  public OrderDetailResponse getOrderDetails(Long orderId) {
    Order order =
        orderRepository
            .findByIdWithFullDetails(orderId)
            .orElseThrow(
                () -> new ResourceNotFoundException("Order not found with id: " + orderId));
    return mapToDetailResponse(order);
  }

  @Override
  @Transactional
  public OrderRoundResponse createOrderRound(Long orderId) {
    Order order =
        orderRepository
            .findById(orderId)
            .orElseThrow(
                () -> new ResourceNotFoundException("Order not found with id: " + orderId));

    Integer maxRoundNumber = orderRoundRepository.findMaxRoundNumberByOrderId(orderId);
    int nextRoundNumber = maxRoundNumber + 1;

    OrderRound round =
        OrderRound.builder()
            .order(order)
            .roundNumber(nextRoundNumber)
            .totalAmount(BigDecimal.ZERO)
            .build();

    round = orderRoundRepository.save(round);
    return mapToRoundResponse(round);
  }

  @Override
  @Transactional
  public OrderItemResponse addItemToRound(Long roundId, OrderItemRequest request) {
    OrderRound round =
        orderRoundRepository
            .findById(roundId)
            .orElseThrow(
                () -> new ResourceNotFoundException("Order round not found with id: " + roundId));

    FoodBeverage foodBeverage =
        foodBeverageRepository
            .findById(request.getFoodBeverageId())
            .orElseThrow(
                () ->
                    new ResourceNotFoundException(
                        "Food/Beverage not found with id: " + request.getFoodBeverageId()));

    OrderItem item =
        OrderItem.builder()
            .orderRound(round)
            .foodBeverage(foodBeverage)
            .quantity(request.getQuantity())
            .price(request.getPrice())
            .build();

    item = orderItemRepository.save(item);

    // Recalculate totals
    recalculateTotals(round);

    return mapToItemResponse(item);
  }

  @Override
  @Transactional
  public OrderItemResponse updateSoldQty(Long itemId, SoldQtyUpdateRequest request) {
    OrderItem item =
        orderItemRepository
            .findById(itemId)
            .orElseThrow(
                () -> new ResourceNotFoundException("Order item not found with id: " + itemId));

    item.setSoldQty(request.getSoldQty());
    item = orderItemRepository.save(item);

    // Recalculate totals up the chain
    recalculateTotals(item.getOrderRound());

    return mapToItemResponse(item);
  }

  private void recalculateTotals(OrderRound round) {
    round.recalculateTotal();
    orderRoundRepository.save(round);

    Order order = round.getOrder();
    order.recalculateTotal();
    orderRepository.save(order);
  }

  private OrderResponse mapToResponse(Order order) {
    return OrderResponse.builder()
        .id(order.getId())
        .shopId(order.getShop().getId())
        .shopName(order.getShop().getName())
        .orderDate(order.getOrderDate())
        .totalAmount(order.getTotalAmount())
        .createdAt(order.getCreatedAt())
        .updatedAt(order.getUpdatedAt())
        .build();
  }

  private OrderDetailResponse mapToDetailResponse(Order order) {
    List<OrderRoundResponse> rounds =
        order.getOrderRounds() != null
            ? order.getOrderRounds().stream()
                .map(this::mapToRoundResponse)
                .toList()
            : new ArrayList<>();

    return OrderDetailResponse.builder()
        .id(order.getId())
        .shopId(order.getShop().getId())
        .shopName(order.getShop().getName())
        .orderDate(order.getOrderDate())
        .totalAmount(order.getTotalAmount())
        .createdAt(order.getCreatedAt())
        .updatedAt(order.getUpdatedAt())
        .rounds(rounds)
        .build();
  }

  private OrderRoundResponse mapToRoundResponse(OrderRound round) {
    List<OrderItemResponse> items =
        round.getOrderItems() != null
            ? round.getOrderItems().stream()
                .map(this::mapToItemResponse)
                .toList()
            : new ArrayList<>();

    return OrderRoundResponse.builder()
        .id(round.getId())
        .orderId(round.getOrder().getId())
        .roundNumber(round.getRoundNumber())
        .totalAmount(round.getTotalAmount())
        .createdAt(round.getCreatedAt())
        .updatedAt(round.getUpdatedAt())
        .items(items)
        .build();
  }

  private OrderItemResponse mapToItemResponse(OrderItem item) {
    return OrderItemResponse.builder()
        .id(item.getId())
        .orderRoundId(item.getOrderRound().getId())
        .foodBeverageId(item.getFoodBeverage().getId())
        .foodBeverageName(item.getFoodBeverage().getName())
        .quantity(item.getQuantity())
        .soldQty(item.getSoldQty())
        .price(item.getPrice())
        .totalAmount(item.getTotalAmount())
        .createdAt(item.getCreatedAt())
        .updatedAt(item.getUpdatedAt())
        .build();
  }
}
