# Ecom — E-commerce Backend

A RESTful e-commerce backend application built using **Java, Spring Boot, Spring Data JPA, and PostgreSQL**.

The project provides APIs for product management and order processing, including product image handling, stock management, and order creation.

The backend is currently implemented. A React frontend is planned as the next phase of development.

## Tech Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.2.0
- **Database:** PostgreSQL
- **ORM:** Hibernate / Spring Data JPA
- **Build Tool:** Maven
- **Utilities:** Lombok
- **API:** RESTful APIs

## Features

### 1. Product Management

- Create new products.
- Retrieve all products.
- Retrieve a product by its ID.
- Update existing products.
- Delete products.
- Upload and retrieve product images.
- Search products using keywords.
- Manage product stock and availability.

### 2. Order Management

- Place orders containing multiple products.
- Generate unique order IDs.
- Retrieve all orders.
- Validate product availability before placing an order.
- Validate requested product quantities.
- Automatically calculate order item prices.
- Automatically update product stock after successful order placement.
- Associate orders with their respective order items and products.
- Use transaction management during order processing.

### 3. Backend Architecture

The project follows a layered architecture to separate responsibilities:

- **Controller Layer:** Handles HTTP requests and API responses.
- **Service Layer:** Contains business logic and application operations.
- **Repository Layer:** Handles database interactions using Spring Data JPA.
- **Model Layer:** Defines database entities and relationships.
- **DTO Layer:** Handles request and response data transfer.

## Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/ayush/SpringEcom/
    │       ├── controller/
    │       │   ├── ProductController.java
    │       │   └── OrderController.java
    │       │
    │       ├── service/
    │       │   ├── ProductService.java
    │       │   └── OrderService.java
    │       │
    │       ├── repo/
    │       │   ├── ProductRepo.java
    │       │   └── OrderRepo.java
    │       │
    │       ├── model/
    │       │   ├── Product.java
    │       │   ├── Order.java
    │       │   ├── OrderItem.java
    │       │   └── dto/
    │       │
    │       └── SpringEcomApplication.java
    │
    └── resources/
        └── application.properties
```

## API Endpoints

### Product APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/products` | Retrieve all products |
| GET | `/product/{id}` | Retrieve a product by ID |
| POST | `/product` | Create a new product |
| PUT | `/product/{id}` | Update an existing product |
| DELETE | `/product/{id}` | Delete a product |
| GET | `/product/search?keyword={keyword}` | Search products |
| GET | `/product/{productId}/image` | Retrieve a product image |

**Note:** Product creation and update use multipart form data to support image uploads.

### Order APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/orders/place` | Place a new order |
| GET | `/orders` | Retrieve all orders |

## Example API Request

### Place an Order

**POST** `/orders/place`

Request body:

```json
{
  "customerName": "John",
  "email": "john@gmail.com",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 2,
      "quantity": 1
    }
  ]
}
```

When an order is placed, the application:

1. Retrieves the requested products from the database.
2. Validates product availability and requested quantities.
3. Calculates the total price for each order item.
4. Updates the stock quantities.
5. Creates an order and associates its order items.
6. Saves the order and returns an order response.

## Database Configuration

This project uses PostgreSQL for persistent data storage.

Create a PostgreSQL database and configure your database connection in `src/main/resources/application.properties`.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the example values with your own PostgreSQL database credentials.

**Important:** Do not commit actual database passwords or other sensitive credentials to GitHub.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java JDK 25
- PostgreSQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/ayush-pun/Ecom.git
```

### 2. Navigate to the project directory

```bash
cd Ecom
```

### 3. Configure PostgreSQL

Create a database in PostgreSQL and update the connection settings in `application.properties`.

### 4. Run the application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## Future Improvements

- [ ] Develop and integrate a React frontend.
- [ ] Implement user registration and authentication.
- [ ] Add role-based authorization.
- [ ] Implement shopping cart functionality.
- [ ] Add order cancellation and stock restoration.
- [ ] Improve exception handling and API validation.
- [ ] Add automated unit and integration tests.

## Project Status

**Backend: Implemented**

Product CRUD operations, product image handling, product search, and basic order management are implemented.

Frontend development and additional e-commerce features are planned.

## Author

**Ayush Pun**

GitHub: [@ayush-pun](https://github.com/ayush-pun)

Project Repository: [Ecom](https://github.com/ayush-pun/Ecom)
