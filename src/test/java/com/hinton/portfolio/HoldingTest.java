package com.hinton.portfolio;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HoldingTest {

    @Test
    void averageCostAcrossTwoBuys() {
        Holding holding = new Holding("INFY");
        holding.buy(10, new BigDecimal("100.00"));
        holding.buy(10, new BigDecimal("200.00"));

        assertEquals(new BigDecimal("150.00"), holding.averageCost());
    }

    @Test
    void rejectsNegativeQuantity() {
        Holding holding = new Holding("INFY");

        assertThrows(IllegalArgumentException.class,
                () -> holding.buy(-5, new BigDecimal("100.00")));
    }

    // Exercise A, step 4: after you add marketValue(BigDecimal price) to Holding,
    // remove the two comment markers below and run this test. It should turn green.
    /*
    @Test
    void marketValueIsQuantityTimesPrice() {
        Holding holding = new Holding("INFY");
        holding.buy(10, new BigDecimal("100.00"));

        assertEquals(new BigDecimal("1200.00"), holding.marketValue(new BigDecimal("120.00")));
    }
    */
}
