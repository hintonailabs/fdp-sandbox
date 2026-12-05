-- People who invest
CREATE TABLE investor (
    id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    city  VARCHAR(50)
);

-- Stocks that can be traded
CREATE TABLE instrument (
    symbol  VARCHAR(20) PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    sector  VARCHAR(50) NOT NULL
);

-- Every buy or sell is one row
CREATE TABLE trade (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    investor_id  BIGINT        NOT NULL REFERENCES investor(id),
    symbol       VARCHAR(20)   NOT NULL REFERENCES instrument(symbol),
    side         VARCHAR(4)    NOT NULL CHECK (side IN ('BUY', 'SELL')),
    quantity     INT           NOT NULL CHECK (quantity > 0),
    price        DECIMAL(12,2) NOT NULL CHECK (price > 0),
    trade_date   DATE          NOT NULL
);
