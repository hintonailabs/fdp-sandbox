package com.hinton.portfolio.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Six web addresses, one for each student mistake in PracticeService.
 * You don't need to change this file. All fixes go in PracticeService.
 */
@RestController
@RequestMapping("/api/practice")
public class PracticeController {

    private final PracticeService practice;

    public PracticeController(PracticeService practice) {
        this.practice = practice;
    }

    // 1. http://localhost:8080/api/practice/1?line=BUY,10
    @GetMapping("/1")
    public String mistake1(@RequestParam String line) {
        return practice.describeTrade(line);
    }

    // 2. http://localhost:8080/api/practice/2
    @GetMapping("/2")
    public String mistake2() {
        return practice.totalCharges();
    }

    // 3. http://localhost:8080/api/practice/3?quantity=ten
    @GetMapping("/3")
    public String mistake3(@RequestParam String quantity) {
        return practice.previewOrder(quantity);
    }

    // 4. http://localhost:8080/api/practice/4
    @GetMapping("/4")
    public List<String> mistake4() {
        return practice.weeklyPrices();
    }

    // 5. http://localhost:8080/api/practice/5
    @GetMapping("/5")
    public String mistake5() {
        return practice.averagePrice();
    }

    // 6. http://localhost:8080/api/practice/6
    @GetMapping("/6")
    public List<String> mistake6() {
        return practice.latestPrices();
    }
}
