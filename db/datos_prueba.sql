USE almacen_perecibles;

-- 1. Productos del prototipo
INSERT INTO productos (nombre, categoria, unidad_medida, umbral_dias) VALUES
 ('Leche evaporada', 'Lácteos', 'UND', 7),
 ('Yogurt Fresa', 'Lácteos', 'UND', 5),
 ('Jugo Frugos', 'Bebidas', 'UND', 4),
 ('Arroz Costeño', 'Abarrotes', 'KG', 30),
 ('Aceite Primor', 'Abarrotes', 'UND', 30),
 ('Leche Gloria Entera', 'Lácteos', 'UND', 30),
 ('Atún Florida', 'Conservas', 'UND', 60),
 ('Mantequilla Laive', 'Lácteos', 'UND', 5);

-- 2. Proveedores
INSERT INTO proveedores (razon_social, ruc, telefono) VALUES
 ('Distribuidora Central S.A.C.', '20100000001', '999111222');

-- 3. Lotes idénticos a tu prototipo (fechas calculadas para que cuadren los días)
INSERT INTO lotes (numero_lote, producto_id, proveedor_id, guia_remision, cantidad_declarada, cantidad_recibida,
                   unidad, fecha_produccion, fecha_vencimiento, fecha_recepcion, estado, observacion) VALUES
 ('LOTE-001', (SELECT id FROM productos WHERE nombre='Leche evaporada'), 1, 'G-001', 100, 100, 'UND', DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_ADD(CURDATE(), INTERVAL 5 DAY), NOW(), 'POR_VENCER', NULL),
 ('LOTE-003', (SELECT id FROM productos WHERE nombre='Yogurt Fresa'), 1, 'G-002', 50, 50, 'UND', DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_ADD(CURDATE(), INTERVAL 2 DAY), NOW(), 'POR_VENCER', NULL),
 ('LOTE-015', (SELECT id FROM productos WHERE nombre='Jugo Frugos'), 1, 'G-003', 200, 200, 'UND', DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_ADD(CURDATE(), INTERVAL 4 DAY), NOW(), 'POR_VENCER', NULL),
 ('LOTE-002', (SELECT id FROM productos WHERE nombre='Arroz Costeño'), 1, 'G-004', 500, 500, 'KG', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 365 DAY), NOW(), 'VIGENTE', NULL),
 ('LOTE-005', (SELECT id FROM productos WHERE nombre='Aceite Primor'), 1, 'G-005', 300, 300, 'UND', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 280 DAY), NOW(), 'VIGENTE', NULL),
 ('LOTE-008', (SELECT id FROM productos WHERE nombre='Leche Gloria Entera'), 1, 'G-006', 400, 400, 'UND', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), NOW(), 'VIGENTE', NULL),
 ('LOTE-011', (SELECT id FROM productos WHERE nombre='Atún Florida'), 1, 'G-007', 150, 150, 'UND', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 65 DAY), NOW(), 'VIGENTE', NULL),
 ('LOTE-007', (SELECT id FROM productos WHERE nombre='Mantequilla Laive'), 1, 'G-008', 80, 80, 'UND', DATE_SUB(CURDATE(), INTERVAL 30 DAY), DATE_SUB(CURDATE(), INTERVAL 1 DAY), NOW(), 'VENCIDO', NULL);

-- 4. Bitácora inicial
INSERT INTO bitacora_ciclo_vida (lote_id, estado_anterior, estado_nuevo, fecha_hora, usuario)
SELECT id, NULL, estado, NOW(), 'carga.inicial' FROM lotes;