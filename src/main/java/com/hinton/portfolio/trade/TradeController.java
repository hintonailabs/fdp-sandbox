package com.hinton.portfolio.trade;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Web addresses for trades. Try them in Swagger: http://localhost:8080/swagger-ui.html
 */
@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService tradeService;

    public TradeController(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    // GET http://localhost:8080/api/trades
    @GetMapping
    public List<Trade> allTrades() {
        return tradeService.allTrades();
    }

    // POST http://localhost:8080/api/trades/buy  (use Swagger to send it)
    @PostMapping("/buy")
    public Trade buy(@RequestBody BuyRequest request) {
        return tradeService.buy(request);
    }
}
