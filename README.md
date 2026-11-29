# Perecibles - Gestión y control de la vida útil de productos perecederos

Proyecto Spring Boot (Java 21, Thymeleaf, Spring Data JPA, MySQL 8) del curso
**Modelamiento y Análisis de Software**. Sigue la estructura del *TUTORIAL SPRING BOOT - Parte 2*:
`controller` / `service` / `dto` / `model` / `repository` y plantillas Thymeleaf en
`resources/templates/<entidad>/` (`index.html` + `form-<entidad>.html`).

- Puerto: `http://localhost:8089`
- Base de datos: MySQL `almacen_perecibles` (script en `db/script.sql`)
- Casos de uso implementados: **CUS05** Registrar recepción de lote, **CUS11** Generar y gestionar
  alertas de vencimiento, **CUS13** Bloquear despacho de lote vencido
- Guía de commits y pruebas: [`docs/GUIA_PASO_A_PASO.md`](docs/GUIA_PASO_A_PASO.md)
