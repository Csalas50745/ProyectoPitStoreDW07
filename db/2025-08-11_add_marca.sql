-- Agregar columna 'marca' sin tocar 'imagen'
ALTER TABLE producto
  ADD COLUMN IF NOT EXISTS marca VARCHAR(50) NULL AFTER imagen;

-- Índice opcional para consultas por marca
CREATE INDEX IF NOT EXISTS idx_producto_marca ON producto (marca);

-- Para MySQL < 8.0.29 (sin IF NOT EXISTS), usar:
-- ALTER TABLE producto ADD COLUMN marca VARCHAR(50) NULL AFTER imagen;
-- CREATE INDEX idx_producto_marca ON producto (marca);
