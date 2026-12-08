# Enterprise Order Management REST API

A training-ready Spring Boot REST API demonstrating Eclipse project setup, REST controllers, request mapping, GET/POST/PUT/DELETE, validation, layered architecture, JPA persistence, and centralized exception handling.

## Technology
- Java 17+
- Spring Boot 3.5.7
- Maven
- Spring Web, Spring Data JPA, Jakarta Validation
- H2 in-memory database

## Import into Eclipse
1. Install a JDK 17 or newer and Eclipse IDE for Enterprise Java and Web Developers.
2. Extract this ZIP.
3. In Eclipse: **File → Import → Maven → Existing Maven Projects**.
4. Browse to the extracted `order-management-rest-api` folder and select `pom.xml`.
5. Finish, then right-click project → **Maven → Update Project**.
6. Run `OrderManagementApplication.java` as **Java Application** (or Spring Boot App if Spring Tools is installed).
7. Confirm startup in the Console. Base URL: `http://localhost:8080`.

## API endpoints
Base path: `/api/v1/orders`

| Method | URL | Purpose | Success |
|---|---|---|---|
| GET | `/api/v1/orders` | List all orders | 200 |
| GET | `/api/v1/orders/{id}` | Get one order | 200 |
| POST | `/api/v1/orders` | Create order | 201 |
| PUT | `/api/v1/orders/{id}` | Replace editable order fields | 200 |
| DELETE | `/api/v1/orders/{id}` | Delete order | 204 |

### Create order example
`POST http://localhost:8080/api/v1/orders`

Header: `Content-Type: application/json`

```json
{
  "customerName": "Aarav Sharma",
  "productName": "Laptop",
  "amount": 74999.00
}
```

### Update order example
`PUT http://localhost:8080/api/v1/orders/1`

```json
{
  "customerName": "Aarav Sharma",
  "productName": "Business Laptop",
  "amount": 79999.00
}
```

## Test error handling
- `GET /api/v1/orders/9999` → 404 with structured `ApiError`.
- `POST /api/v1/orders` with blank `customerName` or amount `0` → 400 with field validation details.
- Unexpected server errors → generic 500 response without exposing internals.

## H2 console
Open `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:ordersdb`
- User: `sa`
- Password: leave blank

The database is in-memory and resets when the application stops. This is intentional for the classroom exercise. For production, configure a managed database, schema migrations (Flyway/Liquibase), authentication/authorization, structured logging, observability, and integration tests.

## Package map
- `controller`: HTTP endpoints and transport concerns
- `service`: business operations and transaction boundary
- `repository`: persistence abstraction
- `entity`: JPA database model
- `dto`: request/response contracts
- `exception`: domain exception, API error model, global handler

## Run tests
From the project directory: `mvn test`

## Postman collection
Import `postman/Order-Management-API.postman_collection.json` into Postman. Run **POST - Create order** first, then use the returned `id` as the `orderId` collection variable for GET/PUT/DELETE.
