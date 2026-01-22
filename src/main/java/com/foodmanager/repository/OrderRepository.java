package com.foodmanager.repository;

import com.foodmanager.entity.Order;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  @Query(
      "SELECT o FROM Order o "
          + "LEFT JOIN FETCH o.shop "
          + "ORDER BY o.orderDate DESC, o.shop.name ASC")
  List<Order> findAllOrderedByDateAndShop();

  @Query(
      "SELECT o FROM Order o "
          + "LEFT JOIN FETCH o.shop "
          + "LEFT JOIN FETCH o.orderRounds r "
          + "LEFT JOIN FETCH r.orderItems i "
          + "LEFT JOIN FETCH i.foodBeverage "
          + "WHERE o.id = :id")
  Optional<Order> findByIdWithFullDetails(@Param("id") Long id);
}
