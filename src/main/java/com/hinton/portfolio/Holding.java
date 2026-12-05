package com.hinton.portfolio;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Holding {

    private final String symbol;
    private int quantity;
    private BigDecimal totalCost;

    public Holding(String symbol) {
        this.symbol = symbol;
        this.quantity = 0;
        this.totalCost = BigDecimal.ZERO;
    }

    public void buy(int quantity, BigDecimal price) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.quantity += quantity;
        this.totalCost = this.totalCost.add(price.multiply(BigDecimal.valueOf(quantity)));
    }

    public BigDecimal averageCost() {
        if (quantity == 0) {
            return BigDecimal.ZERO;
        }
        return totalCost.divide(BigDecimal.valueOf(quantity), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal marketValue(BigDecimal price) {
        return price.multiply(BigDecimal.valueOf(this.quantity));
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getTotalCost() { return totalCost;}
}
