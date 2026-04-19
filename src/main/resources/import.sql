-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;

-- Asumiendo que tu tabla se llama 'product'
INSERT INTO product (id, code_product, name, stock_total, stock_reserve, status, version) 
VALUES 
('123e4567-e89b-12d3-a456-426614174000', 'PROD-001', 'Laptop Gamer', 50, 0, 'ACTIVE', 0),
('7d382cc4-1c2e-41af-bdd6-e8c86d772c76', 'PROD-002', 'Monitor 4K', 20, 0, 'ACTIVE', 0),
('987e6543-e21b-87d3-b123-116614175555', 'PROD-003', 'Mouse Logitech', 20, 0, 'ACTIVE', 0),
('ab9a5bb7-a2cd-4a18-a64d-805aa2ca33ed', 'PROD-004', 'Xiaomi redmi', 5, 0, 'ACTIVE', 0),
('be1317a9-2e24-4db5-afa0-a85dcb08711f', 'PROD-005', 'televisor LG smart', 6, 0, 'ACTIVE', 0),
('a1e61820-bef5-471b-a63d-3bb9b034170e', 'PROD-006', 'Audifonos Cubitt', 5, 0, 'ACTIVE', 0);
