# Leads Service

Manages contact form submissions and lead tracking with RabbitMQ integration.

## Purpose

- Receive contact form submissions from frontend
- Store leads in database
- Process leads asynchronously via RabbitMQ
- Status workflow: new → contacted → qualified
- Admin endpoints for lead management

## Port

**8083**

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
  - Spring for RabbitMQ

### 2. Database Schema

#### Leads Table
```sql
CREATE TABLE leads (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(50),
    message TEXT NOT NULL,
    source VARCHAR(100) DEFAULT 'website',
    status VARCHAR(50) DEFAULT 'new', -- new, contacted, qualified
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_leads_status ON leads(status);
CREATE INDEX idx_leads_created_at ON leads(created_at);
```

### 3. Application Properties (`application.yml`)

```yaml
server:
  port: 8083

spring:
  application:
    name: leads-service
  datasource:
    url: jdbc:postgresql://localhost:5432/portfolio_leads_db
    username: portfolio_user
    password: portfolio_pass
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
  rabbitmq:
    host: localhost
    port: 5672
    username: admin
    password: admin

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

### 4. RabbitMQ Configuration

Create queues and exchanges:
- **Queue**: `leads.queue` (for processing new leads)
- **Exchange**: `leads.exchange` (topic exchange)
- **Routing Key**: `lead.new`

### 5. Endpoints to Implement

#### Public Endpoints

**POST `/api/leads`**
- Create new lead from contact form
- Request body:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1234567890",
  "message": "I'm interested in your services",
  "source": "website"
}
```
- Response: 201 Created with lead ID
- **Action**: Publish message to RabbitMQ queue

#### Admin Endpoints (JWT Required)

**GET `/api/admin/leads`**
- Query params: `status` (optional), `page`, `size`
- Response: Paginated list of leads

**GET `/api/admin/leads/{id}`**
- Response: Single lead details

**PUT `/api/admin/leads/{id}/status`**
- Update lead status
- Request body:
```json
{
  "status": "contacted"  // or "qualified"
}
```

**DELETE `/api/admin/leads/{id}`**
- Delete lead (soft delete recommended)

### 6. Key Components to Build

1. **Lead Entity**: JPA entity with status enum
2. **LeadRepository**: JPA repository with custom queries
3. **LeadService**: Business logic
4. **LeadController**: REST endpoints
5. **RabbitMQ Producer**: Send messages when lead created
6. **RabbitMQ Consumer**: Process leads asynchronously (optional)
7. **Status Enum**: new, contacted, qualified

### 7. RabbitMQ Message Producer

When a lead is created:
```java
@Autowired
private RabbitTemplate rabbitTemplate;

public void publishLeadCreated(Lead lead) {
    rabbitTemplate.convertAndSend(
        "leads.exchange",
        "lead.new",
        lead
    );
}
```

### 8. Optional: RabbitMQ Consumer

Process leads asynchronously:
- Send email notifications
- Update CRM systems
- Generate analytics events
- Send Slack notifications

### 9. Status Workflow

```
new → contacted → qualified
```

- **new**: Just submitted (default)
- **contacted**: Admin has reached out
- **qualified**: Lead is qualified for business

### 10. Dockerfile

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/leads-service-*.jar app.jar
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
- `spring-boot-starter-amqp` (RabbitMQ)

## Notes

- Contact form endpoint must be public (no auth)
- RabbitMQ integration allows async processing
- Status workflow helps track lead progression
- Consider adding email validation
- Rate limiting should be handled at API Gateway
- Consider adding spam detection
- Soft delete recommended for data retention

