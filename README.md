# Java Microservices

Learning project with two Spring Boot services and shared infrastructure (Postgres, RabbitMQ).

| Service | Role | Port |
|---------|------|------|
| `user` | Creates users, publishes email events | 8081 |
| `mail` | Consumes email events, sends mail | 8082 |

Flow: `POST /user` → save user → publish to RabbitMQ queue → mail service consumes.

## Prerequisites

- Java 21
- Docker / Docker Compose
- Maven Wrapper (`./mvnw`) in each service

## Run infrastructure

```bash
cd compose
docker compose up -d
```

| Resource | URL / port | Credentials |
|----------|------------|-------------|
| Postgres | `localhost:5432` | user / user (db: `user`) |
| RabbitMQ AMQP | `localhost:5672` | guest / guest |
| RabbitMQ UI | http://localhost:15672 | guest / guest |

Create the mail database if it does not exist:

```bash
psql -U user -d user -c "CREATE DATABASE mail;"
```

### Mail env vars (`mail/.env`)

Create `mail/.env` (gitignored) with:

```bash
MAIL_USERNAME=you@gmail.com
MAIL_PASSWORD=your-gmail-app-password
```

| Env var | Used by | Purpose |
|---------|---------|---------|
| `MAIL_USERNAME` | `spring.mail.username=${MAIL_USERNAME}` | SMTP / From address |
| `MAIL_PASSWORD` | `spring.mail.password=${MAIL_PASSWORD}` | Gmail app password |

Do not commit `.env` or real mail passwords.

## Run services

```bash
cd user && ./mvnw spring-boot:run
```

Mail needs SMTP credentials from the environment. Spring Boot does **not** load `.env` automatically, so export it first:

```bash
cd mail
set -a && source .env && set +a
./mvnw spring-boot:run
```

## Test user endpoint

With both services and infrastructure running:

```bash
curl -X POST http://localhost:8081/user \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Lovelace","email":"email@domain.com"}'
```

Expected: `201` with the saved user JSON. The user service publishes to RabbitMQ; the mail service should consume and send the email.

## application.properties

### `user` (`user/src/main/resources/application.properties`)

| Property | Purpose | Example |
|----------|---------|---------|
| `server.port` | HTTP port | `8081` |
| `spring.datasource.url` | Postgres JDBC URL | `jdbc:postgresql://localhost:5432/user` |
| `spring.datasource.username` / `password` | DB auth | `user` / `user` |
| `spring.jpa.hibernate.ddl-auto` | Schema update | `update` |
| `spring.rabbitmq.host` / `port` | Broker | `localhost` / `5672` |
| `spring.rabbitmq.username` / `password` | Broker auth | `guest` / `guest` |
| `spring.rabbitmq.virtual-host` | VHost | `/` |
| `broker.queue.email.name` | Queue name (must match mail) | `default.email` |

### `mail` (`mail/src/main/resources/application.properties`)

| Property | Purpose | Example |
|----------|---------|---------|
| `server.port` | HTTP port | `8082` |
| `spring.datasource.url` | Postgres JDBC URL | `jdbc:postgresql://localhost:5432/mail` |
| `spring.datasource.username` / `password` | DB auth | `user` / `user` |
| `spring.jpa.hibernate.ddl-auto` | Schema update | `update` |
| `spring.rabbitmq.*` | Same broker settings as user | see above |
| `broker.queue.email.name` | Queue to consume (must match user) | `default.email` |
| `spring.mail.host` / `port` | SMTP | `smtp.gmail.com` / `587` |
| `spring.mail.username` | SMTP user (from env) | `${MAIL_USERNAME}` |
| `spring.mail.password` | SMTP password (from env) | `${MAIL_PASSWORD}` |
| `spring.mail.properties.mail.smtp.auth` | SMTP auth | `true` |
| `spring.mail.properties.mail.smtp.starttls.enable` | TLS | `true` |

