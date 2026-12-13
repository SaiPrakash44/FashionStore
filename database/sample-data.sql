USE fashion_store;

-- 1. USERS (all three have the password:  Test@123)
INSERT INTO users (full_name, email, password, phone, address) VALUES
('Rahul Sharma', 'rahul@example.com', '$2a$10$CwD9ftb0.OVbDo5dJBp3xuEra29cyjeatESfaAZvPmVByZFH6I7fa', '9876543210', '12, MG Road, Bengaluru, Karnataka 560001'),
('Priya Nair',   'priya@example.com', '$2a$10$CwD9ftb0.OVbDo5dJBp3xuEra29cyjeatESfaAZvPmVByZFH6I7fa', '9845012345', '45, Jayanagar 4th Block, Bengaluru, Karnataka 560011'),
('Amit Verma',   'amit@example.com',  '$2a$10$CwD9ftb0.OVbDo5dJBp3xuEra29cyjeatESfaAZvPmVByZFH6I7fa', '9900112233', '8, Indiranagar, Bengaluru, Karnataka 560038');

-- 2. CATEGORIES (ids will be 1 = Men, 2 = Women, 3 = Kids)
INSERT INTO categories (category_name) VALUES
('Men'),
('Women'),
('Kids');

-- 3. PRODUCTS (ids will be 1 to 18)
INSERT INTO products (category_id, product_name, description, price, image_url, stock, is_featured) VALUES
-- Men (category 1): ids 1-6
(1, 'Classic White Shirt',       'Cotton formal shirt with a regular fit.',            999.00, 'assets/images/men-shirt-1.jpg',    50, TRUE),
(1, 'Slim Fit Blue Jeans',       'Stretch denim jeans with a slim fit.',              1499.00, 'assets/images/men-jeans-1.jpg',    40, FALSE),
(1, 'Printed Cotton T-Shirt',    'Soft round-neck t-shirt for everyday wear.',         599.00, 'assets/images/men-tshirt-1.jpg',   80, TRUE),
(1, 'Casual Kurta',              'Straight-cut cotton kurta for festive wear.',       1199.00, 'assets/images/men-kurta-1.jpg',    30, FALSE),
(1, 'Formal Trousers',           'Wrinkle-resistant trousers for office wear.',       1299.00, 'assets/images/men-trousers-1.jpg', 35, FALSE),
(1, 'Quilted Winter Jacket',     'Warm quilted jacket with a zip front.',             2499.00, 'assets/images/men-jacket-1.jpg',   20, TRUE),
-- Women (category 2): ids 7-12
(2, 'Floral Summer Dress',       'Light and breezy knee-length dress.',               1799.00, 'assets/images/women-dress-1.jpg',  35, TRUE),
(2, 'Cotton Kurti',              'Printed kurti with three-quarter sleeves.',          899.00, 'assets/images/women-kurti-1.jpg',  60, FALSE),
(2, 'High-Waist Jeans',          'Comfortable high-waist stretch jeans.',             1599.00, 'assets/images/women-jeans-1.jpg',  45, FALSE),
(2, 'Silk Blend Saree',          'Elegant saree with a contrast border. Free size.',  2999.00, 'assets/images/women-saree-1.jpg',  20, TRUE),
(2, 'Ribbed Crop Top',           'Stretchable ribbed top for casual outings.',         699.00, 'assets/images/women-top-1.jpg',    55, FALSE),
(2, 'Printed Palazzo Pants',     'Flowy printed palazzo with elastic waist.',          799.00, 'assets/images/women-palazzo-1.jpg',40, FALSE),
-- Kids (category 3): ids 13-18
(3, 'Kids Cartoon T-Shirt',      'Soft cotton t-shirt with a fun print.',              399.00, 'assets/images/kids-tshirt-1.jpg',  70, FALSE),
(3, 'Kids Denim Shorts',         'Durable denim shorts with elastic waist.',           549.00, 'assets/images/kids-shorts-1.jpg',  55, FALSE),
(3, 'Girls Party Frock',         'Pretty frock for parties and occasions.',           1099.00, 'assets/images/kids-frock-1.jpg',   25, TRUE),
(3, 'Boys Ethnic Set',           'Kurta and pyjama set for festivals.',               1299.00, 'assets/images/kids-ethnic-1.jpg',  25, FALSE),
(3, 'Kids Hooded Sweatshirt',    'Cozy fleece hoodie with a front pocket.',            899.00, 'assets/images/kids-hoodie-1.jpg',  30, TRUE),
(3, 'Kids Stretch Jeans',        'Comfortable stretch jeans with soft lining.',        699.00, 'assets/images/kids-jeans-1.jpg',   40, FALSE);

-- 4. CART_ITEMS (current carts)
INSERT INTO cart_items (user_id, product_id, size, quantity) VALUES
-- Rahul: white shirt (M) x2, blue jeans (waist 32), winter jacket (L)
(1, 1,  'M',    2),
(1, 2,  '32',   1),
(1, 6,  'L',    1),
-- Priya: summer dress (S), saree (Free size)
(2, 7,  'S',    1),
(2, 10, 'Free', 1),
-- Amit: kids t-shirt (4-5Y) x2, kids shorts (4-5Y)
(3, 13, '4-5Y', 2),
(3, 14, '4-5Y', 1);

-- 5. ORDERS (ids will be 1 to 4; totals match the items below)
INSERT INTO orders (user_id, total_amount, delivery_address, payment_method, order_status, order_date) VALUES
(1, 2697.00, '12, MG Road, Bengaluru, Karnataka 560001',             'COD', 'Delivered', '2026-10-15 11:30:00'),
(2, 1698.00, '45, Jayanagar 4th Block, Bengaluru, Karnataka 560011', 'COD', 'Shipped',   '2026-11-10 16:45:00'),
(1, 2198.00, '12, MG Road, Bengaluru, Karnataka 560001',             'COD', 'Placed',    '2026-11-22 09:15:00'),
(3, 2498.00, '8, Indiranagar, Bengaluru, Karnataka 560038',          'COD', 'Placed',    '2026-11-24 19:20:00');

-- 6. ORDER_ITEMS (price = price at the time of purchase)
INSERT INTO order_items (order_id, product_id, size, quantity, price) VALUES
-- Order 1 (Rahul): 2 t-shirts (L) + blue jeans (32)  = 1198 + 1499 = 2697
(1, 3,  'L',    2, 599.00),
(1, 2,  '32',   1, 1499.00),
-- Order 2 (Priya): cotton kurti (M) + palazzo (M)    = 899 + 799 = 1698
(2, 8,  'M',    1, 899.00),
(2, 12, 'M',    1, 799.00),
-- Order 3 (Rahul, for his kid): hoodie + ethnic set  = 899 + 1299 = 2198
(3, 17, '6-7Y', 1, 899.00),
(3, 16, '6-7Y', 1, 1299.00),
-- Order 4 (Amit): formal trousers (34) + kurta (L)   = 1299 + 1199 = 2498
(4, 5,  '34',   1, 1299.00),
(4, 4,  'L',    1, 1199.00);