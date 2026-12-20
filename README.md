# Airport Management System — Backend API

## Overview

A Spring Boot REST API for the Semester 4 Final Sprint. It provides airport, airline, aircraft, gate, and flight data for an airport arrivals and departures application, with MySQL persistence.

## Frontend Repository

[Frontend repository](https://github.com/Nolan88-Keyin/FRONTEND-SDAT-DEV-OPS-FINAL-SPRINT-KEYIN.git)

## Project Board
[Project Board](https://github.com/users/Nolan88-Keyin/projects/5)

## Demo Video
[Backend API Demo](https://drive.google.com/file/d/1eduyYnazVk409tLt1cPdEwmOl177l7X_/view?usp=sharing)

## Contributors
- Rebecca Miller
- Nolan Butt

## Technologies

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA and Hibernate
- MySQL 8
- Maven
- Docker
- JUnit and Mockito
- GitHub Actions

## Data Model

| Entity | Relationships |
| --- | --- |
| Airport | Has gates and is referenced by flights as their departure or arrival airport. Stores city and country as fields. |
| Airline | Has aircraft. |
| Aircraft | Belongs to an airline, can be associated with airports, and is referenced by flights. |
| Gate | Belongs to an airport and can be referenced by flights as a departure or arrival gate. |
| Flight | References departure and arrival airports, an aircraft, and departure and arrival gates. |

## API Endpoints

All endpoints are relative to the API host, for example `http://localhost:8080`.

| Resource | Base path | Notes |
| --- | --- | --- |
| Airports | `/api/airports` | Collection requests are paginated. |
| Airlines | `/airlines` | Collection route: `GET /getAllAirlines`. |
| Aircraft | `/aircraft` | Also provides `/paged` and `/{id}/airports`. |
| Gates | `/api/gates` | Collection requests are paginated; filter by airport with `/airport/{airportId}`. |
| Flights | `/flights` | Includes arrivals, departures, and airport-filtered routes. |

### Common Operations

Airports, aircraft, gates, and flights provide create, read, update, and delete operations using the routes below. Airlines also provide CRUD operations, but use `GET /airlines/getAllAirlines` for the collection instead of `GET /airlines`.

| Method | Operation |
| --- | --- |
| `GET /{resource}` | Retrieve a collection (some collections are paginated). |
| `GET /{resource}/{id}` | Retrieve a record by ID. |
| `POST /{resource}` | Create a record. |
| `PUT /{resource}/{id}` | Update a record. |
| `DELETE /{resource}/{id}` | Delete a record. |

### Additional Routes

- `GET /airlines/searchByName/{name}` — find airlines by name.
- `GET /aircraft/paged` — retrieve paginated aircraft.
- `GET /aircraft/{id}/airports` — retrieve airports associated with an aircraft.
- `GET /api/gates/airport/{airportId}` — retrieve gates at an airport.
- `GET /flights/arrivals/{airportId}` — retrieve flights arriving at an airport.
- `GET /flights/departures/{airportId}` — retrieve flights departing from an airport.
- `GET /flights/airport/{airportId}` — retrieve flights associated with an airport.
- `PUT /flights/{id}/status?status={status}` — update a flight's status.

## Local Setup

### Requirements

- Java 21
- MySQL 8
- Git

### Configure the Database

Create a MySQL database named `airport_db`. By default, the application connects to `jdbc:mysql://localhost:3306/airport_db` using the `root` username. The database password must be supplied through the `DB_PASSWORD` environment variable.

For a different database URL or username, set `SPRING_DATASOURCE_URL` or `SPRING_DATASOURCE_USERNAME`.

### Run the API

On macOS or Linux:

```bash
export DB_PASSWORD=your_database_password
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd` in place of `./mvnw`.

The API listens on port `8080`. For example:

```text
http://localhost:8080/api/airports
```

## Run with Docker

Build the image:

```bash
docker build -t airport-management-api .
```

Run the API on the same Docker network as a MySQL database container. Set the database hostname to that container's network name:

```bash
docker run --name airport-api \
  --network airport-network \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/airport_db \
  -e SPRING_DATASOURCE_USERNAME=airport_user \
  -e DB_PASSWORD=your_database_password \
  airport-management-api
```

Replace `mysql` with the database container's network name if different. Do not commit credentials or environment files to the repository.

## Testing

Run the test suite with Maven:

```bash
./mvnw test
```

Service unit tests use JUnit and Mockito. The GitHub Actions workflow runs Maven verification for pushes and pull requests targeting `main`.
