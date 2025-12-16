# Portfolio Service

Manages projects, categories, and certificates for the portfolio website.

## Purpose

- CRUD operations for projects with categories
- Category management (Testing, DevOps, Frontend, Backend, Full Stack, Mobile, Cloud)
- Certificate management
- Redis caching for performance
- Public read endpoints, admin write endpoints

## Port

**8082**

## What to Build Here

### 1. Create Spring Boot Project

Use Spring Initializr with:

- **Spring Boot**: 3.2.0+
- **Dependencies**:
  - Spring Web
  - Spring Data JPA
  - PostgreSQL Driver
  - Eureka Discovery Client
  - Spring Boot Actuator
  - Validation
  - Lombok
  - Spring Cache Abstraction

**Add Manually:**

- `spring-boot-starter-data-redis`
- `com.github.ben-manes.caffeine:caffeine` (Local cache)
- `org.mapstruct:mapstruct` (DTO mapping)
- `org.flywaydb:flyway-core` (Database migrations)

### 2. Database Schema

#### Categories Table

```sql
CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    slug VARCHAR(100) NOT NULL UNIQUE,
    color VARCHAR(50),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Projects Table

```sql
CREATE TABLE projects (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    category_id BIGINT REFERENCES categories(id),
    year VARCHAR(10),
    description TEXT,
    highlights TEXT[], -- PostgreSQL array
    color VARCHAR(50),
    url VARCHAR(500),
    image_url VARCHAR(500),
    featured BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Certificates Table

```sql
CREATE TABLE certificates (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    issuer VARCHAR(255) NOT NULL,
    date VARCHAR(10),
    badge VARCHAR(100),
    category VARCHAR(100), -- String, not FK
    credential_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### 3. Application Properties (`application.yml`)

```yaml
server:
  port: 8082

spring:
  application:
    name: portfolio-service
  datasource:
    url: jdbc:postgresql://localhost:5432/portfolio_portfolio_db
    username: portfolio_user
    password: portfolio_pass
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
  redis:
    host: localhost
    port: 6379
  cache:
    type: caffeine
    caffeine:
      spec: maximumSize=500,expireAfterWrite=10m
    redis:
      time-to-live: 3600000 # 1 hour

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/

flyway:
  enabled: true
  locations: classpath:db/migration
```

### 4. Endpoints to Implement

#### Public Endpoints (No Auth)

**GET `/api/projects`**

- Query params: `category` (optional), `featured` (optional)
- Response: List of projects with category details

**GET `/api/projects/{id}`**

- Response: Single project with category

**GET `/api/categories`**

- Response: List of all categories

**GET `/api/certificates`**

- Query params: `category` (optional)
- Response: List of certificates

#### Admin Endpoints (JWT Required)

**POST `/api/projects`**

- Create new project
- Request body: Project DTO with category_id

**PUT `/api/projects/{id}`**

- Update project

**DELETE `/api/projects/{id}`**

- Delete project

**POST `/api/categories`**

- Create category

**PUT `/api/categories/{id}`**

- Update category

**DELETE `/api/categories/{id}`**

- Delete category (check if projects exist)

**POST `/api/certificates`**

- Create certificate

**PUT `/api/certificates/{id}`**

- Update certificate

**DELETE `/api/certificates/{id}`**

- Delete certificate

### 5. Key Components to Build

1. **Entities**: `Category`, `Project`, `Certificate`
2. **Repositories**: JPA repositories for each entity
3. **DTOs**: Request/Response DTOs using MapStruct
4. **Services**: Business logic with caching
5. **Controllers**: REST controllers
6. **Cache Configuration**: Multi-level cache (Caffeine + Redis)
7. **Security**: JWT filter to extract user from gateway

### 6. Caching Strategy

- **Level 1**: Caffeine (local, 10min TTL)
- **Level 2**: Redis (distributed, 1hr TTL)
- Cache keys: `projects:all`, `projects:category:{category}`, `categories:all`, `certificates:all`
- Invalidate cache on create/update/delete

### 7. Categories to Seed

```sql
INSERT INTO categories (name, slug, color, description) VALUES
('Testing', 'testing', '#FF6B6B', 'Quality assurance and testing projects'),
('DevOps', 'devops', '#4ECDC4', 'DevOps and infrastructure projects'),
('Frontend', 'frontend', '#45B7D1', 'Frontend development projects'),
('Backend', 'backend', '#96CEB4', 'Backend development projects'),
('Full Stack', 'full-stack', '#FFEAA7', 'Full stack development projects'),
('Mobile', 'mobile', '#DDA15E', 'Mobile application projects'),
('Cloud', 'cloud', '#BC6C25', 'Cloud computing projects');
```

### 8. Dockerfile

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/portfolio-service-*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## Dependencies Needed

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `postgresql` (driver)
- `spring-cloud-starter-netflix-eureka-client`
- `spring-boot-starter-actuator`
- `spring-boot-starter-validation`
- `lombok`
- `spring-boot-starter-cache`
- `spring-boot-starter-data-redis`
- `caffeine` (local cache)
- `mapstruct` (DTO mapping)
- `flyway-core` (migrations)

## Notes

- Projects have Many-to-One relationship with Categories
- Certificates use simple category string (not FK)
- Highlights stored as PostgreSQL array
- Featured projects should be prioritized in responses
- Cache invalidation is critical for data consistency
- Use MapStruct for efficient DTO mapping
