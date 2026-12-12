# Usuarios — Arquitectura del microservicio

## Componentes

| Componente | Rol |
|---|---|
| `UsuarioApplication` | Punto de entrada Spring Boot |
| `controller/UsuarioController.java` | API REST expuesta en `/api/usuarios` |
| `service/UsuarioService.java` | Lógica de negocio y transacciones |
| `repository/UsuarioRepository.java` | Acceso JPA al esquema propio `usuarios` |
| `model/Usuario.java` | Entidad de dominio |

El esquema de la base se crea en PostgreSQL o H2 según las variables de entorno. En Railway, se comparte la instancia PostgreSQL pero no las tablas entre servicios.

## Relación con otros microservicios

Suscripciones y Reproducción conservan el identificador de usuario como referencia; no consultan directamente las tablas de Usuarios. La API REST de este servicio es el único acceso al dominio.

La autenticación federada requiere configurar un proveedor OIDC externo. Railway proporciona el alojamiento y la red privada, no un servicio de identidad equivalente.
