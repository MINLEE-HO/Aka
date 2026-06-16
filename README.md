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
- Gradle 8+ or a generated Gradle wrapper
- PostgreSQL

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

## Run

```bash
gradle bootRun
```

If you generate a Gradle wrapper later:

```bash
./gradlew bootRun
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
