package com.hinton.portfolio.trade;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Talks to the TRADE table. Spring writes the SQL for us:
 * findAll(), findById(), save(), count() and more come for free.
 */
public interface TradeRepository extends JpaRepository<Trade, Long> {

    // Day 3 feature ticket: "show all trades for one stock".
    // Add a method here. Hint: Spring can create the query from the method name.
}
