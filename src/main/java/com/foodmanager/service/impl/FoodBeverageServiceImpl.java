package com.foodmanager.service.impl;

import com.foodmanager.dto.FoodBeverageRequest;
import com.foodmanager.dto.FoodBeverageResponse;
import com.foodmanager.entity.FoodBeverage;
import com.foodmanager.exception.ResourceNotFoundException;
import com.foodmanager.repository.FoodBeverageRepository;
import com.foodmanager.service.FoodBeverageService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FoodBeverageServiceImpl implements FoodBeverageService {

  private final FoodBeverageRepository foodBeverageRepository;

  @Override
  @Transactional
  public FoodBeverageResponse createFoodBeverage(FoodBeverageRequest request) {
    FoodBeverage foodBeverage = FoodBeverage.builder().name(request.getName()).build();
    foodBeverage = foodBeverageRepository.save(foodBeverage);
    return mapToResponse(foodBeverage);
  }

  @Override
  @Transactional(readOnly = true)
  public List<FoodBeverageResponse> getAllFoodBeverages() {
    return foodBeverageRepository.findAll().stream().map(this::mapToResponse).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public FoodBeverageResponse getFoodBeverageById(Long id) {
    FoodBeverage foodBeverage =
        foodBeverageRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("Food/Beverage not found with id: " + id));
    return mapToResponse(foodBeverage);
  }

  private FoodBeverageResponse mapToResponse(FoodBeverage fb) {
    return FoodBeverageResponse.builder()
        .id(fb.getId())
        .name(fb.getName())
        .createdAt(fb.getCreatedAt())
        .updatedAt(fb.getUpdatedAt())
        .build();
  }
}
