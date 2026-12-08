package com.hinton.portfolio;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

/**
 * The portfolio the app starts with. Spring calls this once at startup
 * and shares the same Portfolio with every controller that asks for one.
 */
@Configuration
public class SampleData {

    @Bean
    public Portfolio portfolio() {
        Portfolio portfolio = new Portfolio("My first portfolio");

        portfolio.buy("INFY", 10, new BigDecimal("1500.50"));
        portfolio.buy("INFY", 5, new BigDecimal("1600.00"));
        portfolio.buy("TCS", 2, new BigDecimal("4100.00"));

        return portfolio;
    }
}
