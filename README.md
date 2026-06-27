# Trading Signal Tracker

A Spring Boot REST API for managing cryptocurrency trading signals. The application allows users to create, retrieve, delete, and monitor trading signals with real-time market price integration using the Binance API.

## Features

- Create Trading Signals
- Get All Signals
- Get Signal by ID
- Delete Signal
- Track Live Signal Status
- ROI Calculation
- BUY / SELL Validation
- Global Exception Handling
- Swagger API Documentation
- Unit Testing with JUnit & Mockito

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Swagger (OpenAPI)
- JUnit 5
- Mockito
- Binance Public API

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/signals` | Create Signal |
| GET | `/api/signals` | Get All Signals |
| GET | `/api/signals/{id}` | Get Signal By ID |
| DELETE | `/api/signals/{id}` | Delete Signal |
| GET | `/api/signals/{id}/status` | Get Live Status |

## Project Structure

```
src
 ├── controller
 ├── dto
 ├── entity
 ├── enums
 ├── exception
 ├── repository
 ├── service
 ├── util
 ├── validation
```

## Running the Project

Clone the repository

```bash
git clone <repository-url>
```

Run the application

```bash
mvn spring-boot:run
```

Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

## Testing

Run all tests

```bash
mvn test
```

## Author

Shelly Verma