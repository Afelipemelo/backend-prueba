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
       (12, 8);

COMMIT;
