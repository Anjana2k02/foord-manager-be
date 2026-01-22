package com.foodmanager.service.impl;

import com.foodmanager.dto.ShopFoodBeverageRequest;
import com.foodmanager.dto.ShopFoodBeverageResponse;
import com.foodmanager.dto.ShopRequest;
import com.foodmanager.dto.ShopResponse;
import com.foodmanager.entity.FoodBeverage;
import com.foodmanager.entity.Shop;
import com.foodmanager.entity.ShopFoodBeverage;
import com.foodmanager.exception.ResourceNotFoundException;
import com.foodmanager.repository.FoodBeverageRepository;
import com.foodmanager.repository.ShopFoodBeverageRepository;
import com.foodmanager.repository.ShopRepository;
import com.foodmanager.service.ShopService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ShopServiceImpl implements ShopService {

  private final ShopRepository shopRepository;
  private final FoodBeverageRepository foodBeverageRepository;
  private final ShopFoodBeverageRepository shopFoodBeverageRepository;

  @Override
  @Transactional
  public ShopResponse createShop(ShopRequest request) {
    Shop shop = Shop.builder().name(request.getName()).build();
    shop = shopRepository.save(shop);
    return mapToResponse(shop);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ShopResponse> getAllShops() {
    return shopRepository.findAll().stream().map(this::mapToResponse).toList();
  }

  @Override
  @Transactional
  public ShopFoodBeverageResponse assignFoodBeverageToShop(
      Long shopId, ShopFoodBeverageRequest request) {
    Shop shop =
        shopRepository
            .findById(shopId)
            .orElseThrow(() -> new ResourceNotFoundException("Shop not found with id: " + shopId));

    FoodBeverage foodBeverage =
        foodBeverageRepository
            .findById(request.getFoodBeverageId())
            .orElseThrow(
                () ->
                    new ResourceNotFoundException(
                        "Food/Beverage not found with id: " + request.getFoodBeverageId()));

    ShopFoodBeverage sfb =
        shopFoodBeverageRepository
            .findByShopIdAndFoodBeverageId(shopId, request.getFoodBeverageId())
            .map(
                existing -> {
                  existing.setPrice(request.getPrice());
                  return existing;
                })
            .orElseGet(
                () ->
                    ShopFoodBeverage.builder()
                        .shop(shop)
                        .foodBeverage(foodBeverage)
                        .price(request.getPrice())
                        .build());

    sfb = shopFoodBeverageRepository.save(sfb);
    return mapToShopFoodBeverageResponse(sfb);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ShopFoodBeverageResponse> getFoodBeveragesByShop(Long shopId) {
    if (!shopRepository.existsById(shopId)) {
      throw new ResourceNotFoundException("Shop not found with id: " + shopId);
    }
    return shopFoodBeverageRepository.findByShopId(shopId).stream()
        .map(this::mapToShopFoodBeverageResponse)
        .toList();
  }

  private ShopResponse mapToResponse(Shop shop) {
    return ShopResponse.builder()
        .id(shop.getId())
        .name(shop.getName())
        .createdAt(shop.getCreatedAt())
        .updatedAt(shop.getUpdatedAt())
        .build();
  }

  private ShopFoodBeverageResponse mapToShopFoodBeverageResponse(ShopFoodBeverage sfb) {
    return ShopFoodBeverageResponse.builder()
        .id(sfb.getId())
        .shopId(sfb.getShop().getId())
        .foodBeverageId(sfb.getFoodBeverage().getId())
        .foodBeverageName(sfb.getFoodBeverage().getName())
        .price(sfb.getPrice())
        .createdAt(sfb.getCreatedAt())
        .updatedAt(sfb.getUpdatedAt())
        .build();
  }
}
