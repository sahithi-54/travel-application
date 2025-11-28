# travel-application
Overview

This project is a fully functional Spring Boot application demonstrating best practices for building RESTful services. It includes:

Spring Boot

Spring Data JPA

Entity + Repository patterns

CRUD REST APIs

MySQL/PostgreSQL database integration

Logging using SLF4J

Environment-based profiles (dev, test, prod)

Request validation using @Valid, @NotNull, @Size, etc.

Features
Spring Boot

Application built using Spring Boot, leveraging auto-configuration and starter dependencies.

Spring Data JPA

Repository-layer implemented using Spring Data JPA, simplifying database operations with standard CRUD methods.

Entity + Repository Pattern

Clean separation of concerns using:

Entity classes (data models)

Repository interfaces (persistence layer)

CRUD REST APIs

Expose REST endpoints for basic CRUD operations:

Create

Read

Update

Delete

Database Configuration

Supports MySQL or PostgreSQL (select via application profile).
Configuration is defined in application.yml + profiles.

Logging (SLF4J)

Logging setup via SLF4J + Logback.

Spring Profiles

Environment-specific configuration files:

application.yml
application-dev.yml
application-test.yml
application-prod.yml


Activate a profile using:

--spring.profiles.active=dev

Input Validation

API request validation using:

@Valid
@NotNull
@Size
@Email
@Min
@Max


Validation errors automatically return structured error responses.

Project Structure
src/main/java/com/example/project
│
├── controller/        
├── entity/            
├── repository/        
├── service/           
└── exception/         

src/main/resources
│
├── application.yml
├── application-dev.yml
├── application-test.yml
└── application-prod.yml

Tech Stack
Component	Technology
Backend	Spring Boot
ORM	Spring Data JPA
Database	MySQL / PostgreSQL
Validation	Jakarta Validation (JSR-380)
Logging	SLF4J + Logback
Build Tool	Maven / Gradle
