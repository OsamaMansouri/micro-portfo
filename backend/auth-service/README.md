# Auth Service

Authentication and authorization service using JWT tokens with refresh token support.

## Purpose

- Admin authentication (single admin user)
- JWT token generation (Access: 15min, Refresh: 7 days)
- Token blacklisting in Redis
- Password encryption using BCrypt
- User profile endpoint

## Port

**8090**

## What to Build Here

### 1. Create Spring Boot Project

Use Spring Initializr with:
- **Spring Boot**: 3.2.0+
- **Dependencies**:
  - Spring Web
  - Spring Data JPA
  - PostgreSQL Driver
  - Eureka Discovery Client
  - Spring Security
  - Spring Boot Actuator
  - Validation
  - Lombok

**Add Manually:**
- `io.jsonwebtoken:jjwt-api:0.12.3`
- `io.jsonwebtoken:jjwt-impl:0.12.3`
- `io.jsonwebtoken:jjwt-jackson:0.12.3`
- `spring-boot-starter-data-redis`

### 2. Database Schema

Create `Admin` entity:
```java
@Entity
@Table(name = "admins")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password; // BCrypt hashed
    
    private String email;
    // ... getters, setters
}
```

### 3. Application Properties (`application.yml`)

```yaml
server:
  port: 8090

spring:
  application:
    name: auth-service
  datasource:
    url: jdbc:postgresql://localhost:5432/portfolio_db
    username: portfolio_user
    password: portfolio_pass
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
  redis:
    host: localhost
    port: 6379

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/

jwt:
  secret: ${JWT_SECRET:your-256-bit-secret-key-change-in-production}
  access-token-expiration: 900000  # 15 minutes in milliseconds
  refresh-token-expiration: 604800000  # 7 days in milliseconds
```

### 4. Endpoints to Implement

#### POST `/api/auth/login`
Request:
```json
{
  "username": "admin",
  "password": "password"
}
```

Response:
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 900
}
```

#### POST `/api/auth/refresh`
Request:
```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

Response: Same as login

#### POST `/api/auth/logout`
Headers: `Authorization: Bearer <accessToken>`

Response: 200 OK

#### GET `/api/auth/me`
Headers: `Authorization: Bearer <accessToken>`

Response:
```json
{
  "id": 1,
  "username": "admin",
  "email": "admin@example.com"
}
```

### 5. Key Components to Build

1. **JwtTokenProvider**: Generate and validate JWT tokens
2. **JwtAuthenticationFilter**: Filter for Spring Security
3. **TokenBlacklistService**: Store blacklisted tokens in Redis
4. **AdminService**: Business logic for authentication
5. **AdminRepository**: JPA repository
6. **SecurityConfig**: Spring Security configuration

### 6. Security Configuration

- Allow public access to `/api/auth/login` and `/api/auth/refresh`
- Require authentication for `/api/auth/logout` and `/api/auth/me`
- Use JWT authentication for protected endpoints

### 7. Token Blacklisting

When user logs out:
1. Extract token from request
2. Calculate remaining TTL
3. Store token in Redis with TTL
4. Check blacklist before validating tokens

### 8. Dockerfile

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/auth-service-*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## Database Migration (Flyway)

Create initial admin user:
```sql
INSERT INTO admins (username, password, email) 
VALUES ('admin', '$2a$10$...', 'admin@example.com');
```

## Dependencies Needed

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `postgresql` (driver)
- `spring-cloud-starter-netflix-eureka-client`
- `spring-boot-starter-security`
- `spring-boot-starter-actuator`
- `spring-boot-starter-validation`
- `lombok`
- `io.jsonwebtoken:jjwt-*` (JWT)
- `spring-boot-starter-data-redis` (Token blacklisting)

## Notes

- JWT secret must be strong and stored in environment variables
- Refresh tokens should be stored securely (consider database)
- Token blacklisting is essential for logout functionality
- Password must be hashed with BCrypt (strength 10+)
- Single admin user is sufficient for this project

