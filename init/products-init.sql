SELECT 'CREATE DATABASE products_db' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'products_db')\gexec \c products_db;

CREATE TABLE IF NOT EXISTS products
(
    id
    SERIAL
    PRIMARY
    KEY,
    name
    VARCHAR
(
    100
) NOT NULL,
    description TEXT,
    price NUMERIC
(
    10,
    2
) NOT NULL,
    category VARCHAR
(
    50
) NOT NULL,
    images TEXT
    );

INSERT INTO products (name, description, price, category, images)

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
       ('Pantalla Led', 'Pantalla Led de marca lg', 180.50, 'ELECTRONICS_TECHNOLOGY', 'url7.jpg'),
       ('Audífonos Noise Cancelling', 'Audífonos Bluetooth con cancelación de ruido activa', 199.99, 'ELECTRONICS_TECHNOLOGY', 'url8.jpg'),
       ('Botella de Agua Deportiva', 'Botella reutilizable de acero inoxidable 1L', 15.00, 'SPORTS', 'url9.png'),
       ('Protector Solar Facial', 'Protector solar SPF 50 para piel sensible', 18.75, 'HEALTH_BEAUTY', 'url10.jpg'),
       ('Mesa Auxiliar Madera', 'Mesa pequeña de diseño moderno, acabado de roble', 75.50, 'HOME_DECORATION', 'url11.png'),
       ('Router WiFi 6', 'Router de alta velocidad con tecnología WiFi 6', 89.90, 'ELECTRONICS_TECHNOLOGY', 'url12.png'),
       ('Balón de Fútbol Profesional', 'Balón cosido a mano para uso profesional', 55.00, 'SPORTS', 'url13.jpg'),
       ('Crema Hidratante Corporal', 'Crema con ácido hialurónico y vitaminas', 22.00, 'HEALTH_BEAUTY', NULL),
       ('Juego de Sábanas King', 'Sábanas de algodón egipcio de 800 hilos', 95.00, 'HOME_DECORATION', 'url14.png'),
       ('Memoria USB 128GB', 'Unidad USB 3.0 de alta velocidad y 128GB', 29.99, 'ELECTRONICS_TECHNOLOGY', 'url15.jpg'),
       ('Pesa Rusa 10KG', 'Pesa rusa de hierro fundido, 10 kilogramos', 35.90, 'SPORTS', 'url16.jpg'),
       ('Shampoo Anticaída', 'Shampoo con biotina para fortalecer el cabello', 12.50, 'HEALTH_BEAUTY', 'url17.jpg'),
       ('Lámpara de Escritorio LED', 'Lámpara flexible con diferentes niveles de brillo', 40.00, 'HOME_DECORATION', 'url18.png'),
       ('Cargador Rápido USB-C', 'Cargador de pared de 65W con puerto USB-C', 39.99, 'ELECTRONICS_TECHNOLOGY', 'url19.jpg'),
       ('Zapatillas de Running', 'Calzado deportivo ligero con suela amortiguada', 79.99, 'SPORTS', 'url20.jpg'),
       ('Juego de Toallas Baño', 'Set de 4 toallas de baño de microfibra', 49.50, 'HOME_DECORATION', 'url21.png'),
       ('Cepillo Dental Eléctrico', 'Cepillo con sensor de presión y 5 modos', 65.00, 'HEALTH_BEAUTY', 'url22.jpg'),
       ('Smartwatch Deportivo', 'Reloj inteligente con GPS y monitoreo de sueño', 149.00, 'ELECTRONICS_TECHNOLOGY', 'url23.png'),
       ('Smartwatch Deportivo', 'Reloj inteligente con GPS y monitoreo de sueño', 149.00, 'ELECTRONICS_TECHNOLOGY', 'url23.png');
COMMIT;