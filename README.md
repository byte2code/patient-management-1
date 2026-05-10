# Patient Management 1

Spring Boot REST API for managing patients, doctors, and addresses.

## Overview

This service provides a simple healthcare management workflow where patients can be linked to doctors and addresses through REST endpoints backed by JPA.

## Features

- CRUD operations for patients, doctors, and addresses
- Repository, service, and controller test coverage
- MySQL-backed application runtime
- H2-backed test profile
- Separate main and test datasource setup
- Lightweight domain model for patients, doctors, and addresses

## Configuration

- Main application datasource: MySQL
- Test datasource: H2 in-memory database
- Application profile includes `application-test.yml` for test isolation

## Domain Model

- `Patient` represents the primary entity
- `Doctor` captures the assigned medical professional
- `Address` stores the patient's address details

## API Notes

- Each resource supports create, read, update, and delete operations
- Controller tests cover request/response behavior
- Repository tests verify persistence behavior against the H2 profile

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
