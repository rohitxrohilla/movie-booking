# Movie Ticket Booking System

A learning-oriented movie booking monolith built with Java 21, Spring Boot 3, Spring Data JPA, MySQL 8, HTML, CSS, Bootstrap 5 and vanilla JavaScript. The frontend is independently deployable through Nginx; the backend exposes REST APIs.

## Architecture

- `backend`: Spring Boot REST API, layered into controllers, services, repositories, entities, DTOs and exception handling.
- `frontend`: static HTML/CSS/JavaScript. Browser requests use relative `/api` paths.
- `database`: optional MySQL bootstrap script. JPA creates tables in development.
- Booking concurrency: booking service obtains a pessimistic write lock on the show row, checks currently confirmed seats, then writes the booking and its seat rows in one transaction. A unique `(show_id, seat_id)` constraint is a final database-level guard.

## Features

Movie listing and filters; movie and theatre administration APIs; show creation/listing; theatre seat inventory; seat availability; booking confirmation and reference lookup; cancellation before show start. Payment is simulated. No authentication is included, so administration endpoints are intentionally unprotected and should not be exposed publicly as-is.

## Prerequisites

- JDK 21
- Maven 3.9+
- MySQL 8
- Modern browser

## MySQL setup

Create a database and an application user (choose your own password):

```sql
CREATE DATABASE movie_booking CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'movie_app'@'%' IDENTIFIED BY 'replace-with-a-strong-password';
GRANT ALL PRIVILEGES ON movie_booking.* TO 'movie_app'@'%';
FLUSH PRIVILEGES;
```

Set environment variables before starting the backend. For a local MySQL server, set `DB_HOST=localhost` and `DB_PASSWORD` to the password you chose. `DB_URL` can override the complete JDBC URL. Never commit `.env` or real credentials.

## Run backend

```bash
cd backend
export DB_HOST=localhost DB_PORT=3306 DB_NAME=movie_booking
export DB_USERNAME=movie_app DB_PASSWORD='your-local-password'
export DDL_AUTO=update
mvn spring-boot:run
```

The API listens on `http://localhost:8080`. On first startup, sample movies, one theatre, 40 seats and upcoming sample shows are inserted when the corresponding tables are empty. Remove `DemoDataInitializer` when you no longer need demo data.

## Run frontend locally

Serve the `frontend` directory with any static HTTP server (for example `python3 -m http.server 5500`). Configure your local web server to proxy `/api/` to `http://localhost:8080/api/`; the included Nginx config demonstrates the intended reverse-proxy arrangement for a future frontend container. Opening `index.html` directly with `file://` is not supported because browser fetch requests require an HTTP origin and same-origin API routing.

## API reference

All request and response bodies are JSON. Validation errors return HTTP 400; missing resources return 404; business conflicts return 400 or 409.

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/movies?genre=Drama&language=Hindi` | List/filter active movies |
| GET | `/api/movies/{id}` | Movie details |
| POST | `/api/movies` | Create movie |
| PUT | `/api/movies/{id}` | Update movie |
| DELETE | `/api/movies/{id}` | Soft-delete (deactivate) movie |
| GET | `/api/theatres` | List theatres |
| POST | `/api/theatres` | Create theatre |
| PUT | `/api/theatres/{id}` | Update theatre |
| POST | `/api/shows` | Create show |
| GET | `/api/movies/{movieId}/shows` | Upcoming shows for movie |
| GET | `/api/shows/{showId}/seats` | Seat inventory and availability |
| POST | `/api/bookings` | Book seats |
| GET | `/api/bookings/{reference}` | Look up booking |
| POST | `/api/bookings/{reference}/cancel` | Cancel before show starts |
| GET | `/actuator/health` | Health endpoint |

### Sample requests

Create a movie:

```json
{"title":"Example Film","description":"A sample movie","genre":"Drama","language":"Hindi","durationMinutes":120,"rating":8.2,"posterUrl":"https://example.com/poster.jpg","active":true}
```

Create a theatre:

```json
{"name":"Central Cinema","location":"Downtown","totalSeats":40}
```

Create a show (use a future ISO local date-time):

```json
{"movieId":1,"theatreId":1,"startTime":"2030-05-20T18:30:00","ticketPrice":220.00}
```

Book seats:

```json
{"showId":1,"customerName":"Alex Example","customerEmail":"alex@example.com","seatIds":[1,2]}
```

A successful booking returns a `bookingReference`, selected seat labels, `totalAmount`, show details and `status: CONFIRMED`.

## Environment variables

| Variable | Default | Description |
|---|---|---|
| `DB_HOST` | `localhost` | MySQL host; use the Compose service name when containerized |
| `DB_PORT` | `3306` | MySQL port |
| `DB_NAME` | `movie_booking` | Database name |
| `DB_USERNAME` | `movie_app` | Database username |
| `DB_PASSWORD` | `change-me` | Database password; always override |
| `DB_URL` | constructed from above | Optional complete JDBC URL override |
| `SERVER_PORT` | `8080` | Backend HTTP port |
| `DDL_AUTO` | `update` | JPA schema mode; use migrations and `validate` in production |

## Tests

```bash
cd backend
mvn test
```

JUnit 5 and Mockito tests cover duplicate seat rejection, already-booked seat rejection and a controller API response. Extend this suite with a MySQL-backed integration test (for example Testcontainers) before treating the booking workflow as production-ready.

## Deployment notes (intentionally no Dockerfiles/Compose)

The backend reads all DB settings from environment variables. In a Compose network, set `DB_HOST=mysql` (the database service name). Nginx forwards `/api/` to `backend:8080`. Persist MySQL's data directory with a named volume in the Compose file you will build as a separate exercise. Health checks can target `/actuator/health`. No Dockerfile or Compose file is included by design.

## Important limitations / next engineering steps

This is a functional learning baseline, not a production ticketing platform. Add authentication/authorization for admin routes, database migrations (Flyway), stronger cancellation locking, rate limiting, email delivery, audit logging, integration tests against MySQL, and observability before public deployment. Theatre `totalSeats` is descriptive; the actual seat inventory is seeded as 40 demo seats and should be managed through a dedicated seat-admin workflow for real theatres.
