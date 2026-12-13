USE fashion_store;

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
