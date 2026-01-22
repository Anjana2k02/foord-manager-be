package com.foodmanager.service.impl;

import com.foodmanager.dto.FoodItemCreateRequest;
import com.foodmanager.dto.FoodItemResponse;
import com.foodmanager.dto.FoodItemUpdateRequest;
import com.foodmanager.entity.FoodItem;
import com.foodmanager.exception.ResourceNotFoundException;
import com.foodmanager.repository.FoodItemRepository;
import com.foodmanager.service.FoodItemService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class FoodItemServiceImpl implements FoodItemService {
  private final FoodItemRepository foodItemRepository;

  @Override
  public FoodItemResponse create(FoodItemCreateRequest request) {
    FoodItem entity = FoodItem.builder()
        .name(request.getName())
        .calories(request.getCalories())
        .quantity(request.getQuantity())
        .expiryDate(request.getExpiryDate())
        .build();
    return toResponse(foodItemRepository.save(entity));
  }

  @Override
  @Transactional(readOnly = true)
  public FoodItemResponse getById(Long id) {
    return toResponse(getEntity(id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<FoodItemResponse> getAll() {
    return foodItemRepository.findAll().stream()
        .map(this::toResponse)
        .toList();
  }

  @Override
  public FoodItemResponse update(Long id, FoodItemUpdateRequest request) {
    FoodItem entity = getEntity(id);
    entity.setName(request.getName());
    entity.setCalories(request.getCalories());
    entity.setQuantity(request.getQuantity());
    entity.setExpiryDate(request.getExpiryDate());
    return toResponse(entity);
  }

  @Override
  public void delete(Long id) {
    FoodItem entity = getEntity(id);
    foodItemRepository.delete(entity);
  }

  private FoodItem getEntity(Long id) {
    return foodItemRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Food item", id));
  }

  private FoodItemResponse toResponse(FoodItem entity) {
    return FoodItemResponse.builder()
        .id(entity.getId())
        .name(entity.getName())
        .calories(entity.getCalories())
        .quantity(entity.getQuantity())
        .expiryDate(entity.getExpiryDate())
        .build();
  }
}
