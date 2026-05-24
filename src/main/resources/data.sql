INSERT INTO products (sku, name, quantity, price) VALUES ('IPHONE15', 'iPhone 15', 100, 999.99) ON DUPLICATE KEY UPDATE quantity=quantity;
INSERT INTO products (sku, name, quantity, price) VALUES ('SAMSUNG24', 'Samsung Galaxy S24', 50, 899.99) ON DUPLICATE KEY UPDATE quantity=quantity;
