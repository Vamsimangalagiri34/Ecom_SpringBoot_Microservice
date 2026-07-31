INSERT INTO users (user_id, first_name, last_name, email, phone_number, password, status, created_at, updated_at)
VALUES
    ('11111111-1111-1111-1111-111111111111', 'Aarav', 'Sharma', 'aarav.sharma@example.com', '9876543210', 'Password123', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
    ON CONFLICT (user_id) DO NOTHING;

INSERT INTO users (user_id, first_name, last_name, email, phone_number, password, status, created_at, updated_at)
VALUES
    ('22222222-2222-2222-2222-222222222222', 'Meera', 'Patel', 'meera.patel@example.com', '9123456780', 'SecurePass1', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
    ON CONFLICT (user_id) DO NOTHING;

INSERT INTO users (user_id, first_name, last_name, email, phone_number, password, status, created_at, updated_at)
VALUES
    ('33333333-3333-3333-3333-333333333333', 'Rohan', 'Verma', 'rohan.verma@example.com', '9988776655', 'PassWord@99', 'INACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
    ON CONFLICT (user_id) DO NOTHING;

INSERT INTO addresses (address_id, house_number, street, city, state, country, postal_code, phone_number, default_address, address_type, user_id)
VALUES
    ('44444444-4444-4444-4444-444444444444', '12', 'Main Street', 'Mumbai', 'Maharashtra', 'India', '400001', '9876543210', true, 'HOME', '11111111-1111-1111-1111-111111111111')
    ON CONFLICT (address_id) DO NOTHING;

INSERT INTO addresses (address_id, house_number, street, city, state, country, postal_code, phone_number, default_address, address_type, user_id)
VALUES
    ('55555555-5555-5555-5555-555555555555', '45', 'Park Avenue', 'Delhi', 'Delhi', 'India', '110001', '9123456780', true, 'OFFICE', '22222222-2222-2222-2222-222222222222')
    ON CONFLICT (address_id) DO NOTHING;

INSERT INTO addresses (address_id, house_number, street, city, state, country, postal_code, phone_number, default_address, address_type, user_id)
VALUES
    ('66666666-6666-6666-6666-666666666666', '88', 'Lake View Road', 'Bangalore', 'Karnataka', 'India', '560001', '9988776655', false, 'OTHER', '33333333-3333-3333-3333-333333333333')
    ON CONFLICT (address_id) DO NOTHING;
