# Guía paso a paso

## 1. Requisitos
JDK 21 · Spring Tool Suite 4 (STS) · MySQL 8 + Workbench · Git.

## 2. Preparar y abrir el proyecto en STS
1. Ejecuta `db/script.sql` en MySQL Workbench (crea la BD `almacen_perecibles`).
2. En `src/main/resources/application.properties` cambia `spring.datasource.password`.
3. STS → **File > Import > Maven > Existing Maven Projects** → selecciona la carpeta del proyecto.
4. Clic derecho en `PereciblesApplication.java` → **Run As > Spring Boot App**.
5. Abre `http://localhost:8089` (redirige a `/producto`).
6. (Opcional) con la app ya iniciada una vez, ejecuta `db/datos_prueba.sql` para tener lotes de ejemplo.

## 3. Pasos del tutorial aplicados al proyecto

| Paso | Tag | Qué se agrega | Equivale en el tutorial a |
|---|---|---|---|
| 0 | `paso-00-base` | `pom.xml`, `application.properties`, clase principal, `.gitignore` | Parte 1 (proyecto base) |
| 1 | `paso-01-producto-listar` | `Producto`, `ProductoDTO`, repository, service, `ProductoController.index`, `producto/index.html` | Listado de personas |
| 2 | `paso-02-producto-ingresar` | `/ingresar`, `/procesar`, `form-producto.html` | Ingreso de personas |
| 3 | `paso-03-producto-modificar` | `/modificar/{id}` (aquí se configura el umbral de días, RF22) | Modificación de personas |
| 4 | `paso-04-producto-eliminar` | `/eliminar/{id}` + `confirm()` en JavaScript | Eliminación de personas |
| 5 | `paso-05-proveedor` | CRUD completo de `Proveedor` con el mismo patrón | (repetición del patrón) |
| 6 | `paso-06-cus05-recepcion-lote` | `Lote`, `EstadoLote`, bitácora (RF23), `LoteService.saveLote`, `form-lote.html` | CUS05 |
| 7 | `paso-07-cus11-alertas` | `Alerta`, generar alertas, filtros, atender alerta | CUS11 |
| 8 | `paso-08-cus13-bloquear-despacho` | `/lote/vencidos`, `/lote/bloquear`, `/lote/despachar/{id}` | CUS13 |
| 9 | `paso-09-bitacora-datos-prueba` | Listado de bitácora, `db/datos_prueba.sql` | RF23 (consulta) |
| 10 | `paso-10-documentacion` | README y esta guía | — |

## 4. Subir a GitHub paso a paso
Crea un repositorio **vacío** en GitHub (sin README) y, dentro de la carpeta del proyecto:

```bash
git remote add origin https://github.com/TU_USUARIO/perecibles.git

# Subir un paso cada vez (repite cambiando el tag):
git push origin paso-00-base:main
git push origin paso-01-producto-listar:main
git push origin paso-02-producto-ingresar:main
# ... hasta paso-10-documentacion

# O todo de una vez, con sus tags:
git push -u origin main --tags
```

Los commits traen el autor genérico `Equipo Perecibles <equipo@example.com>`; si quieres tu nombre,
configura `git config user.name` / `user.email` antes de hacer tus propios commits.

## 5. Qué probar en cada caso de uso
- **CUS05**: `/lote/ingresar`. Prueba: fecha de vencimiento pasada (se rechaza), cantidad distinta de la
  declarada (exige marcar "Recibir con observación"), campos vacíos. El lote queda en
  `RECIBIDO_PENDIENTE_INSPECCION` y se escribe en `/bitacora`.
- **CUS11**: en `/lote` usa *Pasar a inventario (temporal)* para dejar un lote `VIGENTE`; luego en `/alerta`
  pulsa *Revisar vida útil y generar alertas*. El lote pasa a `POR_VENCER` si sus días restantes ≤ umbral del
  producto. Después *Atender* la alerta y prueba los filtros.
- **CUS13**: `/lote/vencidos` (con `datos_prueba.sql` aparece el lote `L-001`). Selecciona, confirma y
  verifica el estado `VENCIDO` y la bitácora. Luego en `/lote` pulsa *Despachar*: el sistema debe bloquearlo.

## 6. Pendiente (no incluido aún)
Login y roles (usuario fijo `usuario.demo` en la bitácora), CU03/CU04/CU05-rechazo (inspección y
conformidad; hoy hay un atajo temporal), CU06–CU10 (guía de ingreso, ubicación FEFO, retiro y acta de merma),
CU14–CU15 (pérdidas y reporte), notificación al inspector (RF17), recálculo diario automático (RF11).
