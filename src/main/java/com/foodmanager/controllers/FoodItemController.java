package com.foodmanager.controllers;

import com.foodmanager.dto.FoodItemCreateRequest;
import com.foodmanager.dto.FoodItemResponse;
import com.foodmanager.dto.FoodItemUpdateRequest;
import com.foodmanager.service.FoodItemService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/food-items")
@RequiredArgsConstructor
@Validated
public class FoodItemController {
  private final FoodItemService foodItemService;

  @PostMapping
  public ResponseEntity<FoodItemResponse> create(@Valid @RequestBody FoodItemCreateRequest request) {
    FoodItemResponse created = foodItemService.create(request);
    return ResponseEntity.created(URI.create("/api/food-items/" + created.getId())).body(created);
  }

  @GetMapping("/{id}")
  public ResponseEntity<FoodItemResponse> getById(@PathVariable Long id) {
    return ResponseEntity.ok(foodItemService.getById(id));
  }

  @GetMapping
  public ResponseEntity<List<FoodItemResponse>> getAll() {
    return ResponseEntity.ok(foodItemService.getAll());
  }

  @PutMapping("/{id}")
  public ResponseEntity<FoodItemResponse> update(
      @PathVariable Long id,
      @Valid @RequestBody FoodItemUpdateRequest request) {
    return ResponseEntity.ok(foodItemService.update(id, request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    foodItemService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
