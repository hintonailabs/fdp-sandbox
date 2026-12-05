package com.hinton.portfolio.practice;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Code written by a student. Each method has one mistake.
 * For each one: open its web address, compare with "Expected", fix the method,
 * restart the app, and check again.
 */
@Service
public class PracticeService {

    /**
     * Mistake 1. Checks whether a trade line like "BUY,10" is a buy.
     * Expected for line=BUY,10: "This is a buy order"
     */
    public String describeTrade(String tradeLine) {
        String action = tradeLine.split(",")[0];

        if (action.equals("BUY")) {
            return "This is a buy order";
        }
        return "Not a buy order";
    }

    /**
     * Mistake 2. Adds two brokerage charges of Rs 0.10 and Rs 0.20.
     * Expected: "Total charges: 0.30"
     */
    public String totalCharges() {
        double charge1 = 0.10;
        double charge2 = 0.20;
        BigDecimal total = BigDecimal.valueOf(charge1).add(BigDecimal.valueOf(charge2));

        return "Total charges: " + total;
    }

    /**
     * Mistake 3. Reads a quantity typed by the user.
     * Expected for quantity=ten: a message saying the quantity is invalid.
     */
    public String previewOrder(String quantityText) {
        int quantity = 0;

        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            return "Invalid quantity";
        }

        return "Buying " + quantity + " shares";
    }

    /**
     * Mistake 4. Lists the closing price for each day of the week.
     * Expected: 5 lines, Day 1 to Day 5.
     */
    public List<String> weeklyPrices() {
        int[] closingPrices = {1500, 1520, 1490, 1510, 1535};
        List<String> lines = new ArrayList<>();

        for (int i = 0; i < closingPrices.length; i++) {
            lines.add("Day " + (i + 1) + ": " + closingPrices[i]);
        }
        return lines;
    }

    /**
     * Mistake 5. Average buy price: 4505 spent on 2 shares.
     * Expected: "Average price: 2252.5"
     */
    public String averagePrice() {
        int totalSpent = 4505;
        int shares = 2;

        double average = totalSpent / shares;

        return "Average price: " + average;
    }

    /**
     * Mistake 6. Latest price for each stock the user holds.
     * Expected: prices for INFY and TCS, and "WIPRO: no price yet".
     */
    public List<String> latestPrices() {
        Map<String, Double> latest = new HashMap<>();
        latest.put("INFY", 1535.0);
        latest.put("TCS", 4120.0);

        String[] held = {"INFY", "TCS", "WIPRO"};
        List<String> lines = new ArrayList<>();

        for (String symbol : held) {
            if (latest.containsKey(symbol)) {
                double price = latest.get(symbol);
                lines.add(symbol + ": " + price);
            }else {
                lines.add(symbol + ": No price yet" );
            }
        }
        return lines;
    }
}
