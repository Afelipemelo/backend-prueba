SELECT 'CREATE DATABASE inventory_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'inventory_db')\gexec

\c inventory_db;

CREATE TABLE IF NOT EXISTS inventories (id SERIAL PRIMARY KEY, product_id INTEGER UNIQUE NOT NULL, stock INTEGER NOT NULL);

INSERT INTO inventories (product_id, stock)

VALUES (1, 150),
       (2, 200),
       (3, 80),
       (4, 50),
       (5, 30),
       (6, 30),
       (7, 330),
       (8, 50),
       (9, 80),
       (10, 10),
       (11, 12),
       (12, 8),
       (13, 200),
       (14, 80),
       (15, 50),
       (16, 30),
       (17, 30),
       (18, 330),
       (19, 50),
       (20, 80),
       (21, 10),
       (22, 12),
       (23, 8),
       (24, 50),
       (25, 30),
       (26, 30),
       (27, 330),
       (28, 50),
       (29, 80),
       (30, 80);
COMMIT;
