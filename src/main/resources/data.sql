INSERT INTO investor (name, city) VALUES
  ('Anil',   'Hyderabad'),
  ('Bhavya', 'Bengaluru'),
  ('Charan', 'Hyderabad'),
  ('Divya',  NULL);

INSERT INTO instrument (symbol, name, sector) VALUES
  ('INFY',  'Infosys',               'IT'),
  ('TCS',   'Tata Consultancy Services', 'IT'),
  ('WIPRO', 'Wipro',                 'IT'),
  ('HDFCBANK', 'HDFC Bank',          'Banking'),
  ('ICICIBANK', 'ICICI Bank',        'Banking'),
  ('ITC',   'ITC',                   'FMCG');

INSERT INTO trade (investor_id, symbol, side, quantity, price, trade_date) VALUES
  (1, 'INFY',      'BUY',  10, 1500.50, DATE '2026-11-02'),
  (1, 'INFY',      'BUY',   5, 1600.00, DATE '2026-11-10'),
  (1, 'TCS',       'BUY',   2, 4100.00, DATE '2026-11-12'),
  (1, 'INFY',      'SELL',  4, 1650.00, DATE '2026-11-20'),
  (1, 'HDFCBANK',  'BUY',   8, 1720.00, DATE '2026-11-25'),
  (2, 'TCS',       'BUY',   3, 4050.00, DATE '2026-11-03'),
  (2, 'ICICIBANK', 'BUY',  20, 1250.00, DATE '2026-11-05'),
  (2, 'ICICIBANK', 'SELL', 20, 1310.00, DATE '2026-11-28'),
  (2, 'WIPRO',     'BUY',  50,  295.40, DATE '2026-11-15'),
  (2, 'HDFCBANK',  'BUY',   5, 1700.00, DATE '2026-11-18'),
  (3, 'INFY',      'BUY',   7, 1480.00, DATE '2026-11-04'),
  (3, 'WIPRO',     'BUY', 100,  290.00, DATE '2026-11-06'),
  (3, 'WIPRO',     'SELL', 30,  305.00, DATE '2026-11-26'),
  (3, 'TCS',       'BUY',   1, 4200.00, DATE '2026-11-27');
