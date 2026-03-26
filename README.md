# Tournament Management Service

A REST API for managing **cEDH Commander** tournaments — handling players, tournaments, rounds, pods, results, standings, decks, and cards.

---

## Tech Stack

| | |
|---|---|
| **Java** | 17 |
| **Framework** | Spring Boot 3.4.1 |
| **REST** | Jersey (JAX-RS) |
| **Persistence** | Spring Data JPA + Hibernate 6 + MySQL 8 |
| **Auth** | JWT (JJWT 0.12, HMAC-SHA256) + BCrypt |
| **Mapping** | MapStruct 1.6.3 |
| **Utilities** | Lombok |
| **API Contract** | [`tournament-managment-service-api`](../tournament-managment-service-api) |

---

## Architecture

Layered architecture following the VCC pattern:

```
controller/v1/{domain}/   →  implements API contract interfaces
                              catches service exceptions → throws contract exceptions
service/{domain}/         →  business logic (interface + ServiceBean)
                              throws BadRequest / NotFound / InternalError service exceptions
model/                    →  JPA @Entity classes
repository/               →  Spring Data JPA repositories
mappers/                  →  MapStruct mappers (entity ↔ API DTO)
exception/
  service/                →  runtime service exceptions
  mapper/                 →  JAX-RS @Provider ExceptionMapper (→ HTTP 400/404/409/500)
security/                 →  JwtService + TournamentAuthenticationFilter
config/                   →  JerseyConfig
```

### Exception flow

```
Service throws RuntimeException
  → Controller catches → throws contract ResourceException
    → ResourceExceptionMapper → HTTP response with JSON error body
```

---

## Prerequisites

- **Java 17+**
- **Maven 3.8+** (or use the included `./mvnw`)
- **MySQL 8+**

---

## Database Setup

1. Run the DDL scripts in order:

```bash
mysql -u root -p < scripts/ddl/01_DDL_CREATE_DATABASE.sql
mysql -u root -p < scripts/ddl/02_DDL_CREATE_TABLE_CARDS.sql
mysql -u root -p < scripts/ddl/03_DDL_CREATE_ALL_TABLES.sql
```

2. Create the service user (if it doesn't exist):

```sql
CREATE USER 'TOURNAMENT_MANAGEMENT_SERVICE'@'localhost' IDENTIFIED BY 'defaultOwnPassword';
GRANT ALL PRIVILEGES ON TOURNAMENT_MANAGEMENT_SERVICE_OWN.* TO 'TOURNAMENT_MANAGEMENT_SERVICE'@'localhost';
FLUSH PRIVILEGES;
```

---

## Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/TOURNAMENT_MANAGEMENT_SERVICE_OWN
spring.datasource.username=TOURNAMENT_MANAGEMENT_SERVICE
spring.datasource.password=defaultOwnPassword

# Change this in production — must be ≥ 32 characters (256 bits)
jwt.secret=tournament-management-service-secret-key-change-me
jwt.access-token.ttl-seconds=900      # 15 minutes
jwt.refresh-token.ttl-seconds=604800  # 7 days
```

---

## Running the Service

```bash
./mvnw spring-boot:run
```

The service starts on **`http://localhost:8080`**.

---

## API Overview

Base path: **`/api/v1`**

### Authentication (`/auth`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `POST` | `/auth/register` | — | Register a new player |
| `POST` | `/auth/login` | — | Login, receive JWT pair |
| `POST` | `/auth/refresh` | — | Refresh access token |
| `POST` | `/auth/logout` | — | Revoke refresh token |

### Users (`/users`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/users/` | `ADMIN` | List all users |
| `GET` | `/users/{id}` | Any | Get user by ID |
| `PUT` | `/users/{id}` | Any | Update user |
| `DELETE` | `/users/{id}` | `ADMIN` | Delete user |

### Tournaments (`/tournaments`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/tournaments/` | Any | List all tournaments |
| `GET` | `/tournaments/{id}` | Any | Get tournament |
| `POST` | `/tournaments/` | `ADMIN` | Create tournament |
| `PUT` | `/tournaments/{id}` | `ADMIN` | Update tournament |
| `POST` | `/tournaments/{id}/register` | Any | Register current player |
| `DELETE` | `/tournaments/{id}/register` | Any | Unregister current player |
| `DELETE` | `/tournaments/{id}` | `ADMIN` | Delete tournament |

### Rounds (`/tournaments/{tournamentId}/rounds`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/rounds/` | Any | List rounds |
| `GET` | `/rounds/{roundId}` | Any | Get round |
| `POST` | `/rounds/` | `ADMIN` | Create round |
| `PUT` | `/rounds/{roundId}/start` | `ADMIN` | Start round |
| `PUT` | `/rounds/{roundId}/complete` | `ADMIN` | Complete round |

### Pods (`/tournaments/{tournamentId}/rounds/{roundId}/pods`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/pods/` | Any | List pods for round |
| `GET` | `/pods/{podId}` | Any | Get pod |
| `POST` | `/pods/` | `ADMIN` | Create pod (exactly 4 players) |
| `PUT` | `/pods/{podId}/result` | `ADMIN` | Submit result (1 WIN + 3 LOSS or 4 DRAW) |

### Standings (`/tournaments/{tournamentId}/standings`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/standings/` | Any | Full tournament standings |
| `GET` | `/standings/players/{playerId}` | Any | Player's standing |

### Cards (`/cards`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/cards/all` | — | List all cards |
| `GET` | `/cards/{id}` | — | Get card |
| `POST` | `/cards/` | — | Create card |

### Decks (`/decks`)

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/decks/` | Any | Get my decks |
| `GET` | `/decks/{id}` | Any | Get deck by ID |
| `POST` | `/decks/` | Any | Create deck |
| `PUT` | `/decks/{id}` | Any | Update deck |
| `DELETE` | `/decks/{id}` | Any | Delete deck |

### Engineering

| Method | Path | Auth | Description |
|--------|------|------|-------------|
| `GET` | `/engineering/ping` | — | Health check → `"pong"` |

---

## Authentication Flow

All protected endpoints require an `Authorization: Bearer <accessToken>` header.

```
1. POST /auth/register   →  create account
2. POST /auth/login      →  receive { accessToken, refreshToken, expiresIn }
3. Use accessToken in Authorization header
4. POST /auth/refresh    →  get new token pair when accessToken expires
5. POST /auth/logout     →  revoke refreshToken
```

### Roles

- **`PLAYER`** — assigned by default on register
- **`ADMIN`** — required for tournament/round/pod management and user administration

---

## CEDH Scoring Rules

| Outcome | Points |
|---------|--------|
| WIN | 5 |
| DRAW | 1 |
| LOSS | 0 |

Valid pod result combinations (pod size = 4):
- **1 WIN + 3 LOSS**
- **4 DRAW**

---

## Project Structure

```
src/main/java/com/andresmarnez/tournamentmanagementservice/
├── config/               JerseyConfig
├── controller/v1/        auth, user, tournament, round, pod, card, deck, standings, engineering
├── exception/
│   ├── service/          BadRequest/NotFound/InternalError RuntimeExceptions
│   └── mapper/           JAX-RS ResourceExceptionMapper
├── mappers/              MapStruct mappers per domain
├── model/                JPA entities
├── repository/           Spring Data JPA repositories
├── security/             JwtService, TournamentAuthenticationFilter
└── service/              auth, user, tournament, round, pod, card, deck, standings
scripts/
└── ddl/                  Database creation scripts
```
