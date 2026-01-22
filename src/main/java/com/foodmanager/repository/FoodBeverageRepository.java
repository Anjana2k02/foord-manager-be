package com.foodmanager.repository;

import com.foodmanager.entity.FoodBeverage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodBeverageRepository extends JpaRepository<FoodBeverage, Long> {}
