-- Seed categories
INSERT INTO categories (category_id, name, description)
SELECT '11111111-1111-1111-1111-111111111111', 'Electronics', 'Phones, laptops, and smart devices'
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Electronics');

INSERT INTO categories (category_id, name, description)
SELECT '22222222-2222-2222-2222-222222222222', 'Fashion', 'Clothing, shoes, and accessories'
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Fashion');

INSERT INTO categories (category_id, name, description)
SELECT '33333333-3333-3333-3333-333333333333', 'Home & Living', 'Furniture, decor, and everyday essentials'
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Home & Living');

INSERT INTO categories (category_id, name, description)
SELECT '44444444-4444-4444-4444-444444444444', 'Beauty', 'Skincare, makeup, and personal care products'
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Beauty');

INSERT INTO categories (category_id, name, description)
SELECT '55555555-5555-5555-5555-555555555555', 'Sports', 'Fitness gear, outdoor gear, and athletic wear'
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE name = 'Sports');

-- Seed products
INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'iPhone 15 Pro', 'Latest Apple smartphone with titanium frame', 1199.99, 25, 'Apple', (SELECT category_id FROM categories WHERE name = 'Electronics'), 'https://images.unsplash.com/photo-1511707171634-5f897ff02aa9', true, 5, 120, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'iPhone 15 Pro');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'Samsung Galaxy S24', 'Flagship Android phone with AI camera features', 899.00, 30, 'Samsung', (SELECT category_id FROM categories WHERE name = 'Electronics'), 'https://images.unsplash.com/photo-1512496015851-a90fb38ba796', true, 4, 92, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Samsung Galaxy S24');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'Dell XPS 13', 'Ultra-portable laptop with premium display', 1299.00, 18, 'Dell', (SELECT category_id FROM categories WHERE name = 'Electronics'), 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853', true, 4, 76, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Dell XPS 13');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'Wireless Headphones', 'Noise-cancelling Bluetooth headphones', 199.00, 40, 'Sony', (SELECT category_id FROM categories WHERE name = 'Electronics'), 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e', true, 5, 98, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Wireless Headphones');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'Nike Air Max', 'Modern running shoe with premium cushioning', 129.99, 50, 'Nike', (SELECT category_id FROM categories WHERE name = 'Fashion'), 'https://images.unsplash.com/photo-1542291026-7eec264c27ff', true, 4, 85, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Nike Air Max');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'Leather Jacket', 'Classic black jacket made from premium leather', 189.00, 22, 'Zara', (SELECT category_id FROM categories WHERE name = 'Fashion'), 'https://images.unsplash.com/photo-1521572267360-ee0c2909d518', true, 4, 68, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Leather Jacket');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '10101010-1010-1010-1010-101010101010', 'Summer Dress', 'Lightweight floral dress for warm weather', 79.90, 35, 'H&M', (SELECT category_id FROM categories WHERE name = 'Fashion'), 'https://images.unsplash.com/photo-1496747611176-843222e1e57c', true, 4, 57, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Summer Dress');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '11111111-1111-1111-1111-111111111111', 'Cotton T-Shirt', 'Soft everyday tee in several colors', 24.99, 80, 'Uniqlo', (SELECT category_id FROM categories WHERE name = 'Fashion'), 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab', true, 4, 49, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Cotton T-Shirt');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '12121212-1212-1212-1212-121212121212', 'Ergonomic Chair', 'Comfortable office chair with lumbar support', 249.50, 15, 'Horizon', (SELECT category_id FROM categories WHERE name = 'Home & Living'), 'https://images.unsplash.com/photo-1505693416388-ac5ce068fe85', true, 4, 64, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Ergonomic Chair');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '13131313-1313-1313-1313-131313131313', 'Modern Sofa', 'Minimalist sofa crafted for cozy interiors', 699.99, 10, 'IKEA', (SELECT category_id FROM categories WHERE name = 'Home & Living'), 'https://images.unsplash.com/photo-1555041469-53e5f5953db5', true, 5, 71, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Modern Sofa');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '14141414-1414-1414-1414-141414141414', 'Pendant Lamp', 'Warm ambient lighting for modern homes', 89.99, 25, 'Lumina', (SELECT category_id FROM categories WHERE name = 'Home & Living'), 'https://images.unsplash.com/photo-1513694203232-719a280e022f', true, 4, 45, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Pendant Lamp');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '15151515-1515-1515-1515-151515151515', 'Coffee Table', 'Solid wood table with compact storage', 159.00, 20, 'Woodline', (SELECT category_id FROM categories WHERE name = 'Home & Living'), 'https://images.unsplash.com/photo-1519947486511-46149fa0a254', true, 4, 39, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Coffee Table');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '16161616-1616-1616-1616-161616161616', 'Vitamin C Serum', 'Brightening serum for daily skincare', 34.50, 60, 'The Ordinary', (SELECT category_id FROM categories WHERE name = 'Beauty'), 'https://images.unsplash.com/photo-1620916566398-39f1143ab7be', true, 5, 88, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Vitamin C Serum');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '17171717-1717-1717-1717-171717171717', 'Hydrating Cream', 'Rich moisturizer for all skin types', 29.99, 45, 'Cetaphil', (SELECT category_id FROM categories WHERE name = 'Beauty'), 'https://images.unsplash.com/photo-1556228720-195a672e8a03', true, 4, 63, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Hydrating Cream');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '18181818-1818-1818-1818-181818181818', 'Makeup Brush Set', 'Professional set for flawless blending', 49.00, 30, 'E.L.F.', (SELECT category_id FROM categories WHERE name = 'Beauty'), 'https://images.unsplash.com/photo-1571781926291-c477ebfd024b', true, 4, 52, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Makeup Brush Set');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '19191919-1919-1919-1919-191919191919', 'Yoga Mat', 'Non-slip mat for home workouts', 39.99, 55, 'Lululemon', (SELECT category_id FROM categories WHERE name = 'Sports'), 'https://images.unsplash.com/photo-1518611012118-696072aa579a', true, 4, 74, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Yoga Mat');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '20202020-2020-2020-2020-202020202020', 'Fitness Dumbbells', 'Adjustable dumbbells for strength training', 89.00, 28, 'Bowflex', (SELECT category_id FROM categories WHERE name = 'Sports'), 'https://images.unsplash.com/photo-1517836357463-d25dfeac3438', true, 4, 61, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Fitness Dumbbells');

INSERT INTO products (product_id, name, description, price, stock_quantity, brand, category_id, image_url, is_active, rating, review_count, created_at, updated_at)
SELECT '21212121-2121-2121-2121-212121212121', 'Running Backpack', 'Lightweight backpack for daily runs', 54.50, 40, 'North Face', (SELECT category_id FROM categories WHERE name = 'Sports'), 'https://images.unsplash.com/photo-1542291026-7eec264c27ff', true, 4, 48, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Running Backpack');
