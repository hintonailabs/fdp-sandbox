package com.hinton.portfolio;

import java.math.BigDecimal;

/** What the browser sees for one holding. */
public record HoldingView(String symbol, int quantity, BigDecimal averageCost) {

    public static HoldingView from(Holding holding) {
        return new HoldingView(holding.getSymbol(), holding.getQuantity(), holding.averageCost());
    }
}
