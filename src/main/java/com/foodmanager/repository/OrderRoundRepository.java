package com.foodmanager.repository;

import com.foodmanager.entity.OrderRound;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRoundRepository extends JpaRepository<OrderRound, Long> {

  @Query("SELECT COALESCE(MAX(r.roundNumber), 0) FROM OrderRound r WHERE r.order.id = :orderId")
  Integer findMaxRoundNumberByOrderId(@Param("orderId") Long orderId);

  @Query(
      "SELECT r FROM OrderRound r "
          + "LEFT JOIN FETCH r.orderItems i "
          + "LEFT JOIN FETCH i.foodBeverage "
          + "WHERE r.id = :id")
  Optional<OrderRound> findByIdWithItems(@Param("id") Long id);
}
