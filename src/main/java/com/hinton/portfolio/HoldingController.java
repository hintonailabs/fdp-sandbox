package com.hinton.portfolio;

import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * Maps web addresses under /api/holdings to Java methods.
 * Test commit
 */
@RestController
@RequestMapping("/api/holdings")
public class HoldingController {

    private final Portfolio portfolio;

    // Spring passes in the Portfolio created in SampleData.
    public HoldingController(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    // http://localhost:8080/api/holdings
    @GetMapping(path = "/all")
    public List<HoldingView> allHoldings() {
        return portfolio.getHoldings().stream()
                .map(HoldingView::from)
                .toList();
    }

    // Exercise A, step 5: after you add marketValue(BigDecimal price) to Holding,
    // remove the two comment markers below, restart, and open
    // http://localhost:8080/api/holdings/INFY/value?price=1700

    @GetMapping("/{symbol}/value")
    public java.math.BigDecimal marketValue(@org.springframework.web.bind.annotation.PathVariable String symbol,
                                            @org.springframework.web.bind.annotation.RequestParam java.math.BigDecimal price) {
        return portfolio.getHoldings().stream()
                .filter(h -> h.getSymbol().equals(symbol))
                .findFirst()
                .orElseThrow()
                .marketValue(price);
    }

    @GetMapping("/invested")
    public BigDecimal totalInvested(@RequestParam(required = false) String symbol) {
        return portfolio.getHoldings().stream()
                .filter(h -> symbol == null || symbol.equalsIgnoreCase(h.getSymbol()))
                .map(Holding::getTotalCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
