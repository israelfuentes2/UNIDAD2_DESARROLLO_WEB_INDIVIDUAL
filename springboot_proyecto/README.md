
# Proyecto Spring Boot - Arquitectura Hexagonal (CEA Computador)

Proyecto de ejemplo que implementa el Caso de Estudio "Computador" utilizando Spring Boot 3.2, JDK 21 y arquitectura hexagonal (puertos y adaptadores).

## Ejecutar localmente

1. Tener Java 21 y Maven instalados.
2. Ejecutar:
   mvn spring-boot:run

La API estará disponible en `http://localhost:8080/api/v1/computadores`
La consola H2 en `http://localhost:8080/h2-console` (usuario: sa, sin contraseña)

## Endpoints

- `POST /api/v1/computadores` - Crear un computador (enviar JSON con los campos).
- `GET /api/v1/computadores` - Listar computadores.

