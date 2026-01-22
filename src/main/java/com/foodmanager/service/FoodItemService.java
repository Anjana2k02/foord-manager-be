package com.foodmanager.service;

import com.foodmanager.dto.FoodItemCreateRequest;
import com.foodmanager.dto.FoodItemResponse;
import com.foodmanager.dto.FoodItemUpdateRequest;
import java.util.List;

public interface FoodItemService {
  FoodItemResponse create(FoodItemCreateRequest request);

  FoodItemResponse getById(Long id);

  List<FoodItemResponse> getAll();

  FoodItemResponse update(Long id, FoodItemUpdateRequest request);

  void delete(Long id);
}
