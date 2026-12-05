-- =====================================================================
-- Day 3 SQL exercises: the Portfolio Manager database
-- Open http://localhost:8080/h2-console
--   JDBC URL: jdbc:h2:mem:portfolio   User: sa   Password: (leave empty)
-- For every query: PREDICT the result first, then run it.
-- =====================================================================

-- ---------- Part 1: look at the data ----------
-- Q1. All investors.
SELECT * FROM investor;

-- Q2. IT stocks only, sorted by name.
SELECT symbol, name FROM instrument WHERE sector = 'IT' ORDER BY name;

-- Q3. Trades above Rs 1,500 per share, newest first.
SELECT * FROM trade WHERE price > 1500 ORDER BY trade_date DESC;

-- ---------- Part 2: JOIN ----------
-- Q4. Every trade with the investor's name instead of the id.
SELECT i.name, t.symbol, t.side, t.quantity, t.price
FROM trade t
JOIN investor i ON i.id = t.investor_id
ORDER BY i.name, t.trade_date;

-- Q5. Investors and how many trades they made. Who is missing? Why?
SELECT i.name, COUNT(*) AS trades
FROM investor i
JOIN trade t ON t.investor_id = i.id
GROUP BY i.name;

-- Q6. Same, with LEFT JOIN. Compare COUNT(*) and COUNT(t.id) for Divya.
SELECT i.name, COUNT(*) AS count_star, COUNT(t.id) AS count_trades
FROM investor i
LEFT JOIN trade t ON t.investor_id = i.id
GROUP BY i.name
ORDER BY i.name;

-- Q7. Stocks nobody has ever traded.
SELECT ins.symbol, ins.name
FROM instrument ins
LEFT JOIN trade t ON t.symbol = ins.symbol
WHERE t.id IS NULL;

-- ---------- Part 3: GROUP BY, HAVING, CASE ----------
-- Q8. Money spent on buying, per investor.
SELECT i.name, SUM(t.quantity * t.price) AS amount_bought
FROM trade t
JOIN investor i ON i.id = t.investor_id
WHERE t.side = 'BUY'
GROUP BY i.name
ORDER BY amount_bought DESC;

-- Q9. Only investors who bought more than Rs 44,000. WHERE or HAVING?
SELECT i.name, SUM(t.quantity * t.price) AS amount_bought
FROM trade t
JOIN investor i ON i.id = t.investor_id
WHERE t.side = 'BUY'
GROUP BY i.name
HAVING SUM(t.quantity * t.price) > 44000;

-- Q10. Shares still held per investor per stock. A SELL reduces the holding.
SELECT i.name, t.symbol,
       SUM(CASE WHEN t.side = 'BUY' THEN t.quantity ELSE -t.quantity END) AS shares_held
FROM trade t
JOIN investor i ON i.id = t.investor_id
GROUP BY i.name, t.symbol
ORDER BY i.name, t.symbol;

-- ---------- Part 4: window functions ----------
-- Q11. Running total of money spent by each investor, trade by trade.
SELECT i.name, t.trade_date, t.symbol, t.quantity * t.price AS amount,
       SUM(t.quantity * t.price) OVER (PARTITION BY i.id ORDER BY t.trade_date) AS running_total
FROM trade t
JOIN investor i ON i.id = t.investor_id
WHERE t.side = 'BUY'
ORDER BY i.name, t.trade_date;

-- Q12. Each investor's biggest buy (rank 1). Why can't we just use MAX here?
SELECT name, symbol, amount
FROM (
    SELECT i.name, t.symbol, t.quantity * t.price AS amount,
           RANK() OVER (PARTITION BY i.id ORDER BY t.quantity * t.price DESC) AS rnk
    FROM trade t
    JOIN investor i ON i.id = t.investor_id
    WHERE t.side = 'BUY'
) ranked
WHERE rnk = 1;

-- ---------- Part 5: the one big query ----------
-- Q13. Current portfolio report: for every investor and stock still held,
--      shares held, average buy price, amount invested in what is held,
--      sector, and its rank inside that investor's portfolio.
--      Includes investors with nothing held. Build it step by step on screen.
WITH positions AS (
    SELECT t.investor_id,
           t.symbol,
           SUM(CASE WHEN t.side = 'BUY'  THEN t.quantity ELSE -t.quantity END) AS shares_held,
           SUM(CASE WHEN t.side = 'BUY'  THEN t.quantity * t.price ELSE 0 END)  AS buy_amount,
           SUM(CASE WHEN t.side = 'BUY'  THEN t.quantity ELSE 0 END)            AS buy_quantity
    FROM trade t
    GROUP BY t.investor_id, t.symbol
),
held AS (
    SELECT p.*,
           ROUND(p.buy_amount / p.buy_quantity, 2)                     AS avg_buy_price,
           ROUND(p.buy_amount / p.buy_quantity, 2) * p.shares_held     AS invested
    FROM positions p
    WHERE p.shares_held > 0
)
SELECT i.name,
       COALESCE(i.city, 'Not given')                                   AS city,
       h.symbol,
       ins.sector,
       h.shares_held,
       h.avg_buy_price,
       h.invested,
       RANK() OVER (PARTITION BY i.id ORDER BY h.invested DESC)       AS rank_in_portfolio
FROM investor i
LEFT JOIN held h        ON h.investor_id = i.id
LEFT JOIN instrument ins ON ins.symbol = h.symbol
ORDER BY i.name, rank_in_portfolio;

-- ---------- Part 6: student mistakes (find what's wrong, then fix) ----------
-- M1. Student wants investors who bought more than Rs 44,000.
-- SELECT investor_id, SUM(quantity * price) FROM trade
-- WHERE SUM(quantity * price) > 44000 GROUP BY investor_id;

-- M2. Student wants investors with no city.
SELECT * FROM investor WHERE city = NULL;

-- M3. Student wants each trade with the investor's name.
SELECT i.name, t.symbol FROM trade t, investor i;

-- M4. Student wants the average quantity per trade, with decimals.
SELECT SUM(quantity) / COUNT(*) AS avg_quantity FROM trade;
