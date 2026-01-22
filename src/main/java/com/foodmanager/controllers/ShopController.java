package com.foodmanager.controllers;

import com.foodmanager.dto.ShopFoodBeverageRequest;
import com.foodmanager.dto.ShopFoodBeverageResponse;
import com.foodmanager.dto.ShopRequest;
import com.foodmanager.dto.ShopResponse;
import com.foodmanager.service.ShopService;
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
@RequestMapping("/api/shops")
@RequiredArgsConstructor
public class ShopController {

  private final ShopService shopService;

  @PostMapping
  public ResponseEntity<ShopResponse> createShop(@Valid @RequestBody ShopRequest request) {
    ShopResponse response = shopService.createShop(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  public ResponseEntity<List<ShopResponse>> getAllShops() {
    return ResponseEntity.ok(shopService.getAllShops());
  }

  @PostMapping("/{shopId}/food-beverages")
  public ResponseEntity<ShopFoodBeverageResponse> assignFoodBeverageToShop(
      @PathVariable Long shopId, @Valid @RequestBody ShopFoodBeverageRequest request) {
    ShopFoodBeverageResponse response = shopService.assignFoodBeverageToShop(shopId, request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{shopId}/food-beverages")
  public ResponseEntity<List<ShopFoodBeverageResponse>> getFoodBeveragesByShop(
      @PathVariable Long shopId) {
    return ResponseEntity.ok(shopService.getFoodBeveragesByShop(shopId));
  }
}
