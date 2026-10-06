# Project Manager

A modular backend service built with Spring Boot and Spring Modulith for managing projects, tasks, issues, and team discussions.

---

## What and Why

### What is this?
This service is the core API engine for project planning and issue tracking. It manages the full lifecycle of projects, task assignments, linked issues, and comment threads, while providing fuzzy project search, automated notifications, and strict OpenID Connect (OIDC) identity enforcement.

### Why these architectural choices?
- **Spring Modulith & Package-by-Feature**: Code is organized into cohesive feature modules (`project`, `task`, `issue`, `comment`, `notification`). Spring Modulith verifies module boundaries during testing to prevent unauthorized cross-package coupling and maintain architectural integrity.
- **Spring Data JDBC (over JPA/Hibernate)**: Eliminates hidden ORM costs (lazy loading exceptions, automatic dirty-checking overhead, unexpected N+1 queries). Entities are modeled with explicit aggregate boundaries, and database queries remain direct and deterministic.
- **TSID Primary Keys (Vlad Mihalcea)**: All entities use 64-bit Time-Sorted Identifiers. TSIDs combine the security and non-enumerability of UUIDs with the index locality and storage efficiency of 64-bit integers, preventing B-tree fragmentation in PostgreSQL.
- **PostgreSQL `pg_trgm` Search**: Project searches leverage PostgreSQL's trigram matching (`pg_trgm` GIN/GiST index) to provide fast, typo-tolerant fuzzy matching across project names and descriptions without needing external search infrastructure.
- **Spring Application Events**: Domain actions (e.g., issue creation, task closure, assignments) fire decoupled application events handled by `@ApplicationModuleListener`. Background operations like email dispatches run without holding primary database transactions open.
- **Keycloak & OIDC**: Authentication, user accounts, and token validation are managed centrally by Keycloak. The service operates strictly as a stateless OAuth2 Resource Server.
- **Spring Mail**: Delivers transactional notifications and alerts triggered asynchronously by internal domain events.

---

## Tech Stack

| Component | Technology                                                      |
| :--- |:----------------------------------------------------------------|
| **Language & Runtime** | Java 25, Spring Boot 4.x                                        |
| **Architecture** | Spring Modulith, Package-by-Feature, Event-Driven               |
| **Database & Persistence** | PostgreSQL (with `pg_trgm` extension), Spring Data JDBC, Flyway |
| **Identity & Access** | Keycloak, Spring Security (OAuth2 Resource Server / OIDC)       |
| **ID Generation** | TSID (`hypersistence-tsid`)                                     |
| **Search Engine** | Trigram Similarity Search via PostgreSQL `pg_trgm`              |
| **Internal Messaging** | Spring Application Events (`@ApplicationModuleListener`)        |
| **Email Service** | Spring Mail (JavaMailSender)                                    |
| **Build Tool** | Maven                                               |

---

## Module Structure

```text
src/main/java/org/team/projectmanager
├── project/             # Project aggregate, fuzzy search (pg_trgm), project settings
├── task/                # Tasks linked to projects, status lifecycles, closures
├── issue/               # Issues tied to tasks/projects, status workflows
├── comments/            # Threaded discussions on issues
└── common/              # TSID generators, pagination contracts, security helpers ..
```

---

## Getting Started

### Prerequisites
- JDK 25
- Docker and Docker Compose

### Local Email Inspection (Mailpit)
The project defaults to Mailpit for all email operations
- **SMTP Port**: `localhost:1025` (Spring Boot sends emails here by default).
- **Web UI**: Open `http://localhost:8025` to inspect email bodies, headers, and attachments.

### Run the Application

By default, the application starts with the `dev` profile active (`spring.profiles.active=dev`), which enables the following features:
- Security Tracing
- JDBC SQL Tracing
- Sample Seed Data

```bash
./mvnw spring-boot:run
```

---

## Pagination & Search Standards

### Pagination Contract
All collection endpoints (`GET` returning multiple items) support standard query parameters:

- `page`: Page index (zero-based, default: `0`)
- `size`: Items per page (default: `15`, max: `30`)
- `sort`: Direction

**Example Response Envelope:**
```json
{
  "content": [ ... ],
  "pageNumber": 0,
  "pageSize": 20,
  "totalElements": 85,
  "totalPages": 5,
  "hastNext": false
}
```

### Trigram Search (`pg_trgm`)
The search endpoint (`/api/v1/projects/search`) takes a `query` parameter and performs fuzzy matching against project titles

```http
GET /api/v1/projects/search?query=onboardng&page=0&size=20
```

Matches are ranked by trigram word_similarity (`word_similarity(title, ?)`) using a GIN index on PostgreSQL, tolerating minor typos and partial phrases.

---

## API Endpoints

All endpoints require authentication via `Authorization: Bearer <JWT>` header from Keycloak.


### Role-Based Access Control (RBAC)

Access control is enforced via Keycloak realm/client roles mapped into Spring Security:

| Role | Scope & Permissions |
| :--- | :--- |
| `ROLE_USER` | Restricted to contributor workflows: can view resources, but write access is limited to **creating and updating issues and comments**. Cannot create, edit, or delete projects and tasks. |
| `ROLE_MANAGER` | Full operational control: can create, update, close, and delete projects, tasks, and issues. **Exception:** Cannot modify comments authored by other users (comment editing remains strictly restricted to the original author). |


### Projects (`ProjectController`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/projects` | List projects (paginated) |
| `POST` | `/api/v1/projects` | Create a new project |
| `GET` | `/api/v1/projects/{id}` | Get project by ID |
| `PUT` | `/api/v1/projects/{id}` | Update project details |
| `GET` | `/api/v1/projects/search` | Fuzzy project search (`pg_trgm`, paginated) |

### Tasks (`TaskController`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/projects/{projectId}/tasks` | Get all tasks for a project (paginated) |
| `POST` | `/api/v1/projects/{projectId}/tasks` | Create a new task under a project |
| `GET` | `/api/v1/tasks/{taskId}` | Get task details by ID |
| `PUT` | `/api/v1/tasks/{taskId}` | Update task details |
| `PUT` | `/api/v1/tasks/{taskId}/close` | Close/complete a task |
| `DELETE` | `/api/v1/tasks/{taskId}` | Delete a task |

### Issues (`IssueController`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/projects/{projectId}/issues` | Get all issues for a project (paginated) |
| `GET` | `/api/v1/tasks/{taskId}/issues` | Get all issues linked to a task (paginated) |
| `GET` | `/api/v1/user/issues` | Get issues assigned to the current user (paginated) |
| `GET` | `/api/v1/issues/{issueId}` | Get issue details by ID |
| `POST` | `/api/v1/projects/{projectId}/tasks/{taskId}/issues` | Create an issue under a project and task |
| `PUT` | `/api/v1/issues/{issueId}` | Update issue details |
| `GET` | `/api/v1/tasks/{taskId}/issues/close` | Get closed issues for a task |
| `PUT` | `/api/v1/issues/{issueId}/close` | Close an issue |

### Comments (`CommentController`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/v1/issues/{issueId}/comments` | List comments on an issue (paginated) |
| `POST` | `/api/v1/issues/{issueId}/comments` | Post a new comment on an issue |
| `GET` | `/api/v1/comments/{commentId}` | Get single comment by ID |
| `PUT` | `/api/v1/comments/{commentId}` | Edit comment content |
| `DELETE` | `/api/v1/comments/{commentId}` | Remove a comment |

> **Note on Comment Immutability:** `PUT /api/v1/comments/{commentId}` enforces strict author ownership. Even users with `ROLE_MANAGER` cannot alter another user's comment.

---

## Modularity & Verification

To verify module boundaries and generate architecture diagrams:

```bash
./mvnw test -Dtest=*ModularityTests
```

## Credits
- [Spring Boot](https://spring.io/projects/spring-boot) & [Spring Modulith](https://spring.io/projects/spring-modulith) – Core application framework and modular architectural verification.
- [PostgreSQL](https://www.postgresql.org/) – Relational database engine and trigram fuzzy matching via the [`pg_trgm`](https://www.postgresql.org/docs/current/pgtrgm.html) extension.
- [Hypersistence TSID (Vlad Mihalcea)](https://github.com/vladmihalcea/hypersistence-tsid) – Time-Sorted Unique Identifiers for high-performance database indexing.