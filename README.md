# Flight Booking API

A scalable and thread-safe Flight Booking REST API built using Java 17 and Spring Boot.
This project was designed to simulate a real-world airline booking system with concurrent booking protection, validation, exception handling, and clean layered architecture.

---

#Features

1.Create Flights  
2.Book Tickets  
3.Prevent Overbooking  
4.Thread-Safe Booking Logic  
5.RESTful APIs  
6.Global Exception Handling  
7.Unit Testing with JUnit 5  
8.Swagger/OpenAPI Documentation  
9.Clean Layered Architecture  

---

#Tech Stack

- Java 17
- Spring Boot
- Maven
- JUnit 5
- ConcurrentHashMap
- REST APIs
- Swagger / OpenAPI

---

#Project Structure

src/main/java/com/ebay/flightbookingapi

├── controller
├── service
├── repository
├── dto
├── model
├── exception

#Architecture
Controller → Service → Repository

#Execution Details:

1️.Clone Repository
git clone <your-github-url>
2️. Navigate to Project
cd demo
3️. Run Application
./mvnw spring-boot:run

---

Application URL
http://localhost:8080
Swagger API Documentation

After starting the application:

http://localhost:8080/swagger-ui.html
# API Endpoints
a. Create Flight
POST /api/flights

b.Get All Flights
GET /api/flights

c. Book ticket
POST /api/bookings

#Unit tests are implemented using JUnit 5.

##Covered Test Cases

✅ Create Flight Success
✅ Duplicate Flight Validation
✅ Successful Booking
✅ Flight Not Found
✅ No Seats Available

---

##Concurrency Handling

To prevent overbooking during concurrent booking requests:
ConcurrentHashMap is used for thread-safe in-memory storage
Booking logic uses synchronized access to avoid race conditions
This ensures seat count consistency even during simultaneous booking attempts.

---
#Edge Cases Covered
1.duplicate flight
2.invalid flight
3.no seats available
4.validation failures

##Scalability Considerations

For production-scale systems, this solution can be enhanced using:
Relational Database (PostgreSQL/MySQL)
Optimistic/Pessimistic Locking
Redis Distributed Locks
Kafka Event Streaming
Kubernetes Deployment
API Gateway
JWT Authentication
CI/CD Pipelines

##Future Improvements
Database persistence using JPA/Hibernate
Authentication & Authorization using JWT/OAuth2
Docker support
Kubernetes deployment
Distributed caching with Redis
Async event-driven booking using Kafka
Rate limiting
Monitoring with Prometheus/Grafana

##Author
Developed as part of backend engineering assessment by Seema Hegde.
