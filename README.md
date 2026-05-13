Travel Ease - Microservices Based Travel Booking System
--------------------------------------------------------

Overview
----------
Travel Ease is a scalable, production-grade microservices-based backend system designed to handle travel booking workflows. 
The system follows modern distributed architecture principles including service discovery, API gateway routing, and secure authentication.
This project demonstrates real-world backend engineering skills required for product-based companies.

Architecture 
-------------
Microservices Architecture
* API Gateway for centralized routing
* Service Discovery for dynamic service registration
* Secure authentication using JWT
* Inter-service communication via REST APIs

Services Implemented
--------------------
1. User Service
* User registration & management
* Authentication support

2. Booking Service
* Create and manage travel bookings
* Handles booking lifecycle

3. Recommendation Service
* Provides travel recommendations (extensible logic)
* Can be enhanced using ML in future

Security :
---------
* JWT-based Authentication & Authorization
* Secure API access via tokens
* Stateless session management

API Gateway
-----------
* Central entry point for all client requests
* Routes requests to respective microservices
* Handles cross-cutting concerns (auth, logging)

Service Discovery
-----------------
* Implemented using Eureka (or similar)
* Automatic service registration & lookup
* Enables scalability and fault tolerance

Tech Stack
----------
* Java
* Spring Boot
* Spring Cloud (Eureka, Gateway)
* REST APIs
* Maven
* Git & GitHub
* Postman (API Testing)

Key Features
-------------
* Scalable microservices architecture
* Loose coupling between services
* Centralized API routing
* Secure authentication using JWT
* Easily extensible system design

Project Structure
-----------------
* user-service
* booking-service
* recommendation-service
* api-gateway
* service-registry

How to Run Locally
------------------
1. Clone the repository
   git clone https://github.com/vikas007-soni/travel-ease-microservices.git
2. Start Service Registry (Eureka Server)
3. Start all microservices:
   user-service
   booking-service
   recommendation-service
4. Start API Gateway
5. Use Postman to test APIs via Gateway

API Testing
-----------
* Import APIs into Postman
* Authenticate using login endpoint
* Use JWT token for secured endpoints

Future Enhancements
-------------------
* Dockerize all services (containerization)
* Deploy on AWS / Kubernetes
* Add centralized logging (ELK Stack)
* Implement circuit breaker (Resilience4j)
* Add caching (Redis)
* Build frontend using React

What This Project Demonstrates
-----------------------------
* Strong understanding of backend architecture
* Hands-on experience with microservices
* Knowledge of scalable system design
* Practical implementation of security (JWT)
* Real-world engineering practices

Author
-------
Vikas Soni
Software Engineer
GitHub: https://github.com/vikas007-soni/travel-ease-microservices
