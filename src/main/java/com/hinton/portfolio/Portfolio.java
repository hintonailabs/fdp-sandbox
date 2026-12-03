package com.hinton.portfolio;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    private final String name;
    private final Map<String, Holding> holdings = new HashMap<>();

    public Portfolio(String name) {
        this.name = name;
    }

    public void buy(String symbol, int quantity, BigDecimal price) {
        holdings.computeIfAbsent(symbol, Holding::new).buy(quantity, price);
    }

    public Collection<Holding> getHoldings() {
        return Collections.unmodifiableCollection(holdings.values());
    }

    public String getName() {
        return name;
    }

    public static void  main(String[] args) {
        Portfolio op=new Portfolio("bindhu");
        op.buy("$",5, BigDecimal.valueOf(0.05));
    }
}
