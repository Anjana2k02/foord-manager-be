package com.foodmanager.repository;

import com.foodmanager.entity.ShopFoodBeverage;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopFoodBeverageRepository extends JpaRepository<ShopFoodBeverage, Long> {

  List<ShopFoodBeverage> findByShopId(Long shopId);

  @Query(
      "SELECT sfb FROM ShopFoodBeverage sfb "
          + "WHERE sfb.shop.id = :shopId AND sfb.foodBeverage.id = :foodBeverageId")
  Optional<ShopFoodBeverage> findByShopIdAndFoodBeverageId(
      @Param("shopId") Long shopId, @Param("foodBeverageId") Long foodBeverageId);
}
