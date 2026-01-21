# Simple HTTP API

## Description
A simple Java Spring Boot HTTP API with a single endpoint:
GET /hello-world?name=alice

## Behavior
- A–M → 200 OK → { "message": "Hello Alice" }
- N–Z, missing, or empty → 400 Bad Request → { "error": "Invalid Input" }

## How to Run
```bash
mvn spring-boot:run