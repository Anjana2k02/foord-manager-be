package com.foodmanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "order_round_id", nullable = false)
  private OrderRound orderRound;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "food_beverage_id", nullable = false)
  private FoodBeverage foodBeverage;

  @Column(nullable = false)
  private Integer quantity;

  @Column(name = "sold_qty")
  private Integer soldQty;

  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal price;

  @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
  private BigDecimal totalAmount;

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private OffsetDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private OffsetDateTime updatedAt;

  /** Sets sold_qty to quantity if not provided on insert. */
  @PrePersist
  public void prePersist() {
    if (this.soldQty == null) {
      this.soldQty = this.quantity;
    }
    validateSoldQty();
    calculateTotalAmount();
  }

  /** Validates sold_qty on update. */
  @PreUpdate
  public void preUpdate() {
    validateSoldQty();
    calculateTotalAmount();
  }

  /** Validates that sold_qty does not exceed quantity. */
  private void validateSoldQty() {
    if (this.soldQty != null && this.quantity != null && this.soldQty > this.quantity) {
      throw new IllegalArgumentException(
          "sold_qty (" + this.soldQty + ") cannot exceed quantity (" + this.quantity + ")");
    }
  }

  /** Calculates total_amount based on sold_qty and price. */
  private void calculateTotalAmount() {
    if (this.soldQty != null && this.price != null) {
      this.totalAmount = this.price.multiply(BigDecimal.valueOf(this.soldQty));
    }
  }

  /** Returns the effective sold quantity (defaults to quantity if null). */
  public Integer getEffectiveSoldQty() {
    return this.soldQty != null ? this.soldQty : this.quantity;
  }

  /** Calculates total based on sold_qty. */
  public BigDecimal calculateSoldTotal() {
    int qty = getEffectiveSoldQty();
    return this.price != null ? this.price.multiply(BigDecimal.valueOf(qty)) : BigDecimal.ZERO;
  }
}
