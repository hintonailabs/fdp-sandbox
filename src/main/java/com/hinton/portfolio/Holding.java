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

    // sell shares
    public void sell(int q, double p) {
        System.out.println("selling " + q);
        this.quantity = this.quantity - q;
        double avg = totalCost.doubleValue() / (quantity + q);
        // totalCost = totalCost.subtract(BigDecimal.valueOf(avg * q));
        this.totalCost = BigDecimal.valueOf(totalCost.doubleValue() - avg * q);
    }

    public BigDecimal averageCost() {
        if (quantity == 0) {
            return BigDecimal.ZERO;
        }
        return totalCost.divide(BigDecimal.valueOf(quantity), 2, RoundingMode.HALF_UP);
    }

    public double profit(double currentPrice) {
        double x = currentPrice * quantity - totalCost.doubleValue();
        return x;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }
}
