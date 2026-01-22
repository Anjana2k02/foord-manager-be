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
@Table(name = "order_rounds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRound {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "order_id", nullable = false)
  private Order order;

  @Column(name = "round_number", nullable = false)
  private Integer roundNumber;

  @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
  @Builder.Default
  private BigDecimal totalAmount = BigDecimal.ZERO;

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private OffsetDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private OffsetDateTime updatedAt;

  @OneToMany(mappedBy = "orderRound", cascade = CascadeType.ALL, orphanRemoval = true)
  @Builder.Default
  private List<OrderItem> orderItems = new ArrayList<>();

  /** Calculates total amount based on sold_qty of all items. */
  public BigDecimal calculateTotalFromSoldQty() {
    if (orderItems == null || orderItems.isEmpty()) {
      return BigDecimal.ZERO;
    }
    return orderItems.stream()
        .map(OrderItem::calculateSoldTotal)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  /** Recalculates and updates the total_amount field. */
  public void recalculateTotal() {
    this.totalAmount = calculateTotalFromSoldQty();
  }

  /** Adds an order item and sets the bidirectional relationship. */
  public void addOrderItem(OrderItem item) {
    orderItems.add(item);
    item.setOrderRound(this);
  }

  /** Removes an order item and clears the relationship. */
  public void removeOrderItem(OrderItem item) {
    orderItems.remove(item);
    item.setOrderRound(null);
  }
}
