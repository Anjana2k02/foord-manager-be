package com.foodmanager.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "shop_id", nullable = false)
  private Shop shop;

  @Column(name = "order_date", nullable = false)
  private LocalDate orderDate;

  @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
  @Builder.Default
  private BigDecimal totalAmount = BigDecimal.ZERO;

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private OffsetDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private OffsetDateTime updatedAt;

  @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
  @Builder.Default
  private List<OrderRound> orderRounds = new ArrayList<>();

  /** Calculates total amount based on sold_qty from all rounds. */
  public BigDecimal calculateTotalFromSoldQty() {
    if (orderRounds == null || orderRounds.isEmpty()) {
      return BigDecimal.ZERO;
    }
    return orderRounds.stream()
        .map(OrderRound::calculateTotalFromSoldQty)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  /** Recalculates and updates the total_amount field. */
  public void recalculateTotal() {
    this.totalAmount = calculateTotalFromSoldQty();
  }

  /** Adds an order round and sets the bidirectional relationship. */
  public void addOrderRound(OrderRound round) {
    orderRounds.add(round);
    round.setOrder(this);
  }

  /** Removes an order round and clears the relationship. */
  public void removeOrderRound(OrderRound round) {
    orderRounds.remove(round);
    round.setOrder(null);
  }
}
