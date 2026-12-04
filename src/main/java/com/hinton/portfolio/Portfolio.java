package com.hinton.portfolio;

import java.math.BigDecimal;
import java.util.*;

public class Portfolio {

    private final String name;
    private final Map<String, Holding> holdings = new HashMap<>();

    public Portfolio(String name) {
        this.name = name;
    }

    public void buy(String symbol, int quantity, BigDecimal price) {
        holdings.computeIfAbsent(symbol, Holding::new).buy(quantity, price);
    }

    public void sell(String s, int q, double p) {
        try {
            holdings.get(s).sell(q, p);
        } catch (Exception e) {
        }
    }

    public double totalProfit(Map<String, Double> prices) {
        double total = 0;
        for (String k : holdings.keySet()) {
            total = total + holdings.get(k).profit(prices.get(k));
        }
        return total;
    }

    public Collection<Holding> getHoldings() {
        return Collections.unmodifiableCollection(holdings.values());
    }

    public String getName() {
        return name;
    }
}
