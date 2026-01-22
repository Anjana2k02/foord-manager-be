package com.foodmanager.service;

import com.foodmanager.dto.FoodBeverageRequest;
import com.foodmanager.dto.FoodBeverageResponse;
import java.util.List;

public interface FoodBeverageService {
  FoodBeverageResponse createFoodBeverage(FoodBeverageRequest request);

  List<FoodBeverageResponse> getAllFoodBeverages();

  FoodBeverageResponse getFoodBeverageById(Long id);
}
