# Aka

Aka is a mobile app that helps users turn their own memories into a book.
The backend in this repository is a Spring Boot 3 MVP foundation.

## Core Philosophy

1. Aka never creates new memories. Aka is an editor, and the user is the only author.
2. User input must remain free-form.
3. The original memorial text must always be saved and used as evidence in book creation.
4. Users can create a book at any time, regardless of input volume.
5. Sparse input may produce a sparse, short draft.
6. AI does not ask questions.
7. AI does not guide the user.
8. AI does not invent events, emotions, dialogue, motives, causal relationships, or lessons.
9. AI edits only from user-provided text, photo captions, dates, and tags.
10. Generated sections should be grounded in stored memorials.

## Current MVP Scope

- Gradle-based Spring Boot 3 project
- PostgreSQL JPA configuration
- Shared `BaseEntity` auditing
- Domain entities and repositories for users, projects, memorials, media, facts, drafts, evidence maps, and AI jobs
- Project creation API
- Memorial creation API
- AI job creation after memorial persistence
- Book draft creation API using a mock AI client

Actual LLM calls are intentionally not implemented yet. The server uses `AiClient` with `MockAiClient` so the API flow can be exercised without exposing any model API key to clients.

## Requirements

- Java 17+
- `curl` and `unzip` for the no-install local run script
- PostgreSQL for the default profile
- Docker is optional if you want to run PostgreSQL through `docker compose`

## Quick Local Run

For a quick local smoke test without installing Gradle or PostgreSQL, use the H2-backed local profile:

```bash
./scripts/run-local.sh
```

The script downloads Gradle into `.gradle-local/` and starts Spring Boot with:

```text
--spring.profiles.active=local
```

Once running, the API is available at:

```text
http://localhost:8080
```

The local H2 console is available at:

```text
http://localhost:8080/h2-console
```

Use this JDBC URL in the console:

```text
jdbc:h2:mem:aka
```

## Database

Create a local PostgreSQL database and user:

```sql
create database aka;
create user aka with encrypted password 'aka';
grant all privileges on database aka to aka;
```

The default connection is:

```text
jdbc:postgresql://localhost:5432/aka
username: aka
password: aka
```

Override with environment variables:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/aka
export DB_USERNAME=aka
export DB_PASSWORD=aka
```

If Docker is installed, you can start PostgreSQL with:

```bash
docker compose up -d
```

## Run

With an installed Gradle:

```bash
gradle bootRun
```

With the default PostgreSQL profile:

```bash
DB_URL=jdbc:postgresql://localhost:5432/aka DB_USERNAME=aka DB_PASSWORD=aka gradle bootRun
```

## API Examples

Create a project:

```bash
curl -X POST http://localhost:8080/api/projects \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": "00000000-0000-0000-0000-000000000001",
    "title": "My Aka Book",
    "rawIntent": "A book from scattered family memories"
  }'
```

Create a memorial:

```bash
curl -X POST http://localhost:8080/api/projects/{projectId}/memorials \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": "00000000-0000-0000-0000-000000000001",
    "originalText": "I remember the rain on the day we moved.",
    "eventDate": "2001-07-13",
    "datePrecision": "DAY"
  }'
```

Create a book draft:

```bash
curl -X POST http://localhost:8080/api/projects/{projectId}/book-drafts \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": "00000000-0000-0000-0000-000000000001"
  }'
```
