package com.hinton.portfolio.trade;

import java.math.BigDecimal;

/** The JSON a client sends to buy shares. */
public record BuyRequest(Long investorId, String symbol, int quantity, BigDecimal price) {
}
