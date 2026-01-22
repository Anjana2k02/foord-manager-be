package com.foodmanager.service;

import com.foodmanager.dto.ShopFoodBeverageRequest;
import com.foodmanager.dto.ShopFoodBeverageResponse;
import com.foodmanager.dto.ShopRequest;
import com.foodmanager.dto.ShopResponse;
import java.util.List;

public interface ShopService {
  ShopResponse createShop(ShopRequest request);

  List<ShopResponse> getAllShops();

  ShopFoodBeverageResponse assignFoodBeverageToShop(Long shopId, ShopFoodBeverageRequest request);

  List<ShopFoodBeverageResponse> getFoodBeveragesByShop(Long shopId);
}
