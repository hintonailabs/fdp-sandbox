package com.hinton.portfolio.trade;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Business rules for trades. The controller calls this; this calls the repository.
 */
@Service
public class TradeService {

    private final TradeRepository tradeRepository;

    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    public List<Trade> allTrades() {
        return tradeRepository.findAll();
    }

    public Trade buy(BuyRequest request) {
        if (request.quantity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be positive");
        }
        if (request.price() == null || request.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Price must be positive");
        }

        Trade trade = new Trade(request.investorId(), request.symbol(), "BUY",
                request.quantity(), request.price(), LocalDate.now());
        return tradeRepository.save(trade);
    }
}
