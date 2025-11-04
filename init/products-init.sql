SELECT 'CREATE DATABASE products_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'products_db')\gexec

\c products_db;

CREATE TABLE IF NOT EXISTS products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price NUMERIC(10,2) NOT NULL,
    category VARCHAR(50) NOT NULL,
    images TEXT
    );

INSERT INTO products (name,description, price, category, images)

VALUES ('Laptop Pro', 'Portátil de alto rendimiento', 1200.00, 'ELECTRONICS_TECHNOLOGY', 'url1.jpg,url2.png'),
       ('Camiseta Algodón', 'Camiseta básica de algodón', 25.50, 'SPORTS', 'url3.jpg'),
       ('Leche Entera', 'Leche de litro larga duración', 3.20, 'HEALTH_BEAUTY', NULL),
       ('Laptop Pro', 'Portátil de alto rendimiento y 16GB RAM', 1200.00, 'ELECTRONICS_TECHNOLOGY', 'url1.jpg,url2.png'),
       ('Camiseta Algodón', 'Camiseta básica de algodón suave', 25.50, 'SPORTS', 'url3.jpg'),
       ('Leche Entera', 'Leche de litro larga duración', 3.20, 'HEALTH_BEAUTY', NULL),
       ('Libro de Ciencia', 'Un tomo completo sobre física moderna', 45.99, 'HOME_DECORATION', 'url4.png,url5.jpg'),
       ('Silla de Oficina', 'Silla ergonómica de malla transpirable', 150.00, 'HOME_DECORATION', 'url6.png'),
       ('Mouse Inalámbrico', 'Mouse óptico con sensor de precisión', 345.50, 'ELECTRONICS_TECHNOLOGY', 'url7.jpg'),
       ('Teclado mecanico', 'Teclado mecanico con sensor de precisión', 200.50, 'ELECTRONICS_TECHNOLOGY', 'url7.jpg'),
       ('MIcrofono', 'Microfono ultra sensible sensor de precisión', 16.50, 'ELECTRONICS_TECHNOLOGY', 'url7.jpg'),
       ('Pantalla Led', 'Pantalla Led de marca lg', 180.50, 'ELECTRONICS_TECHNOLOGY', 'url7.jpg');

COMMIT;