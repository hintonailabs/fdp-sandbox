package com.hinton.portfolio.trade;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * One row of the TRADE table. @Entity tells Spring this class is stored in the database.
 */
@Entity
@Table(name = "trade")
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "investor_id")
    private Long investorId;

    private String symbol;

    private String side;

    private int quantity;

    private BigDecimal price;

    @Column(name = "trade_date")
    private LocalDate tradeDate;

    protected Trade() {
        // needed by JPA
    }

    public Trade(Long investorId, String symbol, String side, int quantity, BigDecimal price, LocalDate tradeDate) {
        this.investorId = investorId;
        this.symbol = symbol;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
        this.tradeDate = tradeDate;
    }

    public Long getId() { return id; }
    public Long getInvestorId() { return investorId; }
    public String getSymbol() { return symbol; }
    public String getSide() { return side; }
    public int getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }
    public LocalDate getTradeDate() { return tradeDate; }
}
