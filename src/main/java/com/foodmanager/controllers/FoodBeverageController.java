package com.foodmanager.controllers;

import com.foodmanager.dto.FoodBeverageRequest;
import com.foodmanager.dto.FoodBeverageResponse;
import com.foodmanager.service.FoodBeverageService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/food-beverages")
@RequiredArgsConstructor
public class FoodBeverageController {

  private final FoodBeverageService foodBeverageService;

  @PostMapping
  public ResponseEntity<FoodBeverageResponse> createFoodBeverage(
      @Valid @RequestBody FoodBeverageRequest request) {
    FoodBeverageResponse response = foodBeverageService.createFoodBeverage(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  public ResponseEntity<List<FoodBeverageResponse>> getAllFoodBeverages() {
    return ResponseEntity.ok(foodBeverageService.getAllFoodBeverages());
  }

  @GetMapping("/{id}")
  public ResponseEntity<FoodBeverageResponse> getFoodBeverageById(@PathVariable Long id) {
    return ResponseEntity.ok(foodBeverageService.getFoodBeverageById(id));
  }
}
