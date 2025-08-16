-- ====== SEMILLAS PARA CATEGORÍAS Y PRODUCTOS ======
-- Ejecuta esto en tu BD (ajusta IDs si es necesario).

-- Categorías
INSERT INTO categoria(descripcion, imagen, activo) VALUES
('Laptops', NULL, 1),
('Accesorios', NULL, 1);

-- Productos (usa 'imagen' como URL o ruta pública)
INSERT INTO producto(id_categoria, descripcion, detalle, precio, existencias, imagen, marca, activo) VALUES
(1, 'Laptop Pro 14"', 'Intel i5, 16GB, 512GB SSD', 899.99, 8, 'https://via.placeholder.com/600x400?text=Laptop+Pro', 'Dell', 1),
(1, 'Ultrabook 13"', 'AMD Ryzen 7, 16GB, 1TB SSD', 1099.00, 5, 'https://via.placeholder.com/600x400?text=Ultrabook', 'HP', 1),
(2, 'Mouse Inalámbrico', '2.4GHz, silencioso', 19.90, 50, 'https://via.placeholder.com/600x400?text=Mouse', 'Logitech', 1),
(2, 'Teclado Mecánico', 'RGB, switches brown', 69.00, 20, 'https://via.placeholder.com/600x400?text=Teclado', 'Redragon', 1);
