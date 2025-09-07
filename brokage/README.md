# Brokage Firm Challenge (Spring Boot + JWT + H2)

This project is a backend service for a **brokage firm order management system**.  
It is built with **Spring Boot, Spring Security (JWT), Spring Data JPA, and H2 in-memory database**.

---

## 🚀 Features

- **Users**
  - Register / Login with JWT authentication
  - View their own assets (portfolio)
  - Create, list, and cancel stock orders
- **Admin**
  - View all users
  - Match (finalize) pending orders
- **Assets**
  - `size` → total holdings of an asset
  - `usableSize` → available (unlocked) amount
- TRY (Turkish Lira) is also stored as an asset.
  - Every new user starts with **10,000 TRY** balance.

---

## 🛠️ Requirements

- Java 17+

---

## ✅ Test Coverage

- Current test coverage: **44% line coverage**

---

## 📦 Run the Project Locally

### 1. Build and Run the project
```bash
mvn clean package
java -jar target/brokage-0.0.1-SNAPSHOT.jar
```

## Postman Collection

{
"info": {
"_postman_id": "9290dfb6-2a5c-4214-9647-70e60ebfe95e",
"name": "Brokerage API (JWT)",
"description": "Brokerage Firm Challenge API with JWT Auth",
"schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
},
"item": [
{
"name": "Register Admin",
"request": {
"method": "POST",
"header": [],
"url": {
"raw": "http://localhost:8080/auth/register?username=admin&password=admin123&isAdmin=true",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"auth",
"register"
],
"query": [
{
"key": "username",
"value": "admin"
},
{
"key": "password",
"value": "admin123"
},
{
"key": "isAdmin",
"value": "true"
}
]
}
},
"response": []
},
{
"name": "Register User1",
"request": {
"method": "POST",
"header": [],
"url": {
"raw": "http://localhost:8080/auth/register?username=user1&password=1234&isAdmin=false",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"auth",
"register"
],
"query": [
{
"key": "username",
"value": "user1"
},
{
"key": "password",
"value": "1234"
},
{
"key": "isAdmin",
"value": "false"
}
]
}
},
"response": []
},
{
"name": "Login as User1",
"request": {
"method": "POST",
"header": [],
"url": {
"raw": "http://localhost:8080/auth/login?username=user1&password=1234",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"auth",
"login"
],
"query": [
{
"key": "username",
"value": "user1"
},
{
"key": "password",
"value": "1234"
}
]
}
},
"response": []
},
{
"name": "Login as Admin",
"request": {
"method": "POST",
"header": [],
"url": {
"raw": "http://localhost:8080/auth/login?username=admin&password=admin123",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"auth",
"login"
],
"query": [
{
"key": "username",
"value": "admin"
},
{
"key": "password",
"value": "admin123"
}
]
}
},
"response": []
},
{
"name": "Create BUY Order (User1)",
"request": {
"method": "POST",
"header": [
{
"key": "Authorization",
"value": "Bearer {{user1_token}}",
"type": "text"
}
],
"url": {
"raw": "http://localhost:8080/orders?customerId=2&assetName=AAPL&side=BUY&size=5&price=100",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"orders"
],
"query": [
{
"key": "customerId",
"value": "2"
},
{
"key": "assetName",
"value": "AAPL"
},
{
"key": "side",
"value": "BUY"
},
{
"key": "size",
"value": "5"
},
{
"key": "price",
"value": "100"
}
]
}
},
"response": []
},
{
"name": "List Orders (User1)",
"request": {
"method": "GET",
"header": [
{
"key": "Authorization",
"value": "Bearer {{user1_token}}",
"type": "text"
}
],
"url": {
"raw": "http://localhost:8080/orders?customerId=2&startDate=2025-01-01T00:00:00&endDate=2025-12-31T23:59:59",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"orders"
],
"query": [
{
"key": "customerId",
"value": "2"
},
{
"key": "startDate",
"value": "2025-01-01T00:00:00"
},
{
"key": "endDate",
"value": "2025-12-31T23:59:59"
}
]
}
},
"response": []
},
{
"name": "Cancel Order (User1)",
"request": {
"method": "DELETE",
"header": [
{
"key": "Authorization",
"value": "Bearer {{user1_token}}",
"type": "text"
}
],
"url": {
"raw": "http://localhost:8080/orders/1",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"orders",
"1"
]
}
},
"response": []
},
{
"name": "Match Order (Admin)",
"request": {
"method": "POST",
"header": [
{
"key": "Authorization",
"value": "Bearer {{admin_token}}",
"type": "text"
}
],
"url": {
"raw": "http://localhost:8080/admin/matchOrder/2",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"admin",
"matchOrder",
"2"
]
}
},
"response": []
},
{
"name": "List Assets (User1)",
"request": {
"method": "GET",
"header": [
{
"key": "Authorization",
"value": "Bearer {{user1_token}}",
"type": "text"
}
],
"url": {
"raw": "http://localhost:8080/assets?customerId=2",
"protocol": "http",
"host": [
"localhost"
],
"port": "8080",
"path": [
"assets"
],
"query": [
{
"key": "customerId",
"value": "2"
}
]
}
},
"response": []
},
{
"name": "admin see all users",
"request": {
"method": "GET",
"header": []
},
"response": []
}
],
"variable": [
{
"key": "user1_token",
"value": ""
},
{
"key": "admin_token",
"value": ""
}
]
}