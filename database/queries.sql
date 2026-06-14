-- View all users
SELECT * FROM users;

-- View all products
SELECT * FROM products;

-- View orders
SELECT * FROM orders;

-- Product count
SELECT COUNT(*) FROM products;

-- Total sales
SELECT SUM(total_amount) FROM orders;

-- Top expensive products
SELECT * FROM products
ORDER BY price DESC;

-- Search products
SELECT * FROM products
WHERE LOWER(name)
LIKE '%laptop%';

-- Products by category
SELECT * FROM products
WHERE category='Electronics';