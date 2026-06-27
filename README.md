# Spring Boot RESTful API

A simple CRUD REST API built using Spring Boot.

## 📌 Features

- Create Product
- Get All Products
- Get Product by ID
- Update Product
- Delete Product

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## 📁 Project Structure

```
src
 ├── controller
 ├── dto
 ├── model
 ├── repository
 ├── service
 └── resources
```

## 🚀 API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/products` | Create Product |
| GET | `/api/products` | Get All Products |
| GET | `/api/products/{id}` | Get Product by ID |
| PUT | `/api/products/{id}` | Update Product |
| DELETE | `/api/products/{id}` | Delete Product |

## 🧪 Sample Request

### Create Product

```json
{
    "name": "Laptop",
    "price": 50000
}
```

## ▶️ Run the Project

```bash
mvn spring-boot:run
```

Then open:

```
http://localhost:8080/api/products
```

## 👨‍💻 Author

Bhavani Ponde