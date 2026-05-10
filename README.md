# Patient Management 1

Spring Boot REST API for managing patients, doctors, and addresses.

## Features

- CRUD operations for patients, doctors, and addresses
- Repository, service, and controller test coverage
- MySQL-backed application runtime
- H2-backed test profile

## Endpoints

- `GET /patients/{id}`
- `POST /patients/`
- `PUT /patients/`
- `DELETE /patients/{id}`
- `GET /doctors/{id}`
- `POST /doctors/`
- `PUT /doctors/`
- `DELETE /doctors/{id}`
- `GET /addresses/{id}`
- `POST /addresses/`
- `PUT /addresses/`
- `DELETE /addresses/{id}`

## Stack

- Java 17
- Spring Boot 3.0.0
- Spring Data JPA
- MySQL
- H2 for tests
- Lombok
