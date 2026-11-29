-- OPCIONAL: datos de prueba. Ejecutar DESPUES de arrancar la app una vez (para que Hibernate cree las tablas).
USE almacen_perecibles;

INSERT INTO productos (nombre, categoria, unidad_medida, umbral_dias) VALUES
 ('Leche entera 1L', 'Lácteos', 'UND', 7),
 ('Yogurt natural 1L', 'Lácteos', 'UND', 5),
 ('Pechuga de pollo', 'Carnes', 'KG', 3);

INSERT INTO proveedores (razon_social, ruc, telefono) VALUES
 ('Lácteos del Sur S.A.C.', '20100000001', '999111222'),
 ('Avícola Lima S.A.C.',    '20100000002', '999333444');

-- Tres lotes ya en inventario (VIGENTE): uno vencido, uno por vencer y uno lejano.
INSERT INTO lotes (numero_lote, producto_id, proveedor_id, guia_remision, cantidad_declarada, cantidad_recibida,
                   unidad, fecha_produccion, fecha_vencimiento, fecha_recepcion, estado, observacion) VALUES
 ('L-001', (SELECT id FROM productos WHERE nombre='Leche entera 1L'),  (SELECT id FROM proveedores WHERE ruc='20100000001'),
  'T001-0001', 100, 100, 'UND', DATE_SUB(CURDATE(), INTERVAL 30 DAY), DATE_SUB(CURDATE(), INTERVAL 3 DAY),  NOW(), 'VIGENTE', NULL),
 ('L-002', (SELECT id FROM productos WHERE nombre='Yogurt natural 1L'),(SELECT id FROM proveedores WHERE ruc='20100000001'),
  'T001-0002',  50,  50, 'UND', DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_ADD(CURDATE(), INTERVAL 2 DAY),  NOW(), 'VIGENTE', NULL),
 ('L-003', (SELECT id FROM productos WHERE nombre='Pechuga de pollo'),(SELECT id FROM proveedores WHERE ruc='20100000002'),
  'T002-0001',  80,  80, 'KG',  CURDATE(),                            DATE_ADD(CURDATE(), INTERVAL 60 DAY), NOW(), 'VIGENTE', NULL);

INSERT INTO bitacora_ciclo_vida (lote_id, estado_anterior, estado_nuevo, fecha_hora, usuario)
SELECT id, NULL, 'VIGENTE', NOW(), 'carga.inicial' FROM lotes WHERE numero_lote IN ('L-001','L-002','L-003');
