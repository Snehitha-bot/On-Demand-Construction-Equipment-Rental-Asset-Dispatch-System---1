# On-Demand Construction Equipment Rental & Asset Dispatch System

## Project Overview

The **On-Demand Construction Equipment Rental & Asset Dispatch System** is a microservices-based application designed to simplify construction equipment rental and dispatch management.

The system helps contractors manage equipment information, submit rental requests, and coordinate equipment dispatch efficiently through a centralized platform.

This project is developed as part of the **SOA Programming and Microservices** course.

## Problem Statement

Construction contractors often face difficulties finding available construction equipment, managing rental requests, tracking equipment availability, and coordinating delivery.

Traditional manual processes can result in delays, inefficient resource utilization, and difficulties in maintaining rental records.

Our proposed system addresses these challenges through a modular microservices architecture.

## Objectives

- Simplify construction equipment rental management.
- Maintain contractor information.
- Manage construction equipment details and availability.
- Handle equipment rental requests.
- Manage equipment dispatch operations.
- Provide centralized API access through an API Gateway.
- Enable service discovery using Eureka Server.
- Improve scalability and maintainability through microservices.

## System Architecture

The application follows a Microservices Architecture consisting of the following services:

1. **Contractor Service**
   - Register and manage contractor information.
   - Perform contractor CRUD operations.

2. **Equipment Service**
   - Manage construction equipment details.
   - Maintain equipment information and availability.

3. **Rental Service**
   - Create and manage equipment rental requests.
   - Maintain rental information and status.

4. **Dispatch Service**
   - Manage equipment dispatch details.
   - Coordinate equipment delivery information.

5. **Eureka Server**
   - Provides service registration and discovery.
   - Maintains the registry of available microservices.

6. **API Gateway**
   - Provides a single entry point for client requests.
   - Routes requests to the appropriate microservice.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Microservice development |
| Spring Cloud | Microservices integration |
| Spring Cloud Gateway | API routing |
| Netflix Eureka | Service discovery |
| Spring Data JPA | Database operations |
| MySQL | Database management |
| REST API | Service communication |
| Maven | Dependency management |
| Postman | API testing |
| Eclipse IDE | Development environment |
| Git & GitHub | Version control |

## Architecture Flow

Client / Postman  
↓  
API Gateway  
↓  
Contractor Service / Equipment Service / Rental Service / Dispatch Service  
↓  
MySQL Database

Eureka Server is used for service registration and discovery.

## API Gateway

The API Gateway acts as the centralized entry point for accessing the microservices.

Example endpoints:

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/contractor` | Create contractor |
| GET | `/contractor/1` | Retrieve contractor |
| PUT | `/contractor/1` | Update contractor |
| DELETE | `/contractor/1` | Delete contractor |

All endpoints are accessed through the configured API Gateway.

Example base URL:

`http://localhost:8080`

## Service Discovery

Netflix Eureka Server is used to register and discover the microservices.

Default Eureka dashboard:

`http://localhost:8761`

## Installation and Execution

### Prerequisites

- Java JDK
- Eclipse IDE or another Java IDE
- Maven
- MySQL Server
- Postman

### Steps to Run

1. Clone the repository:

   `git clone YOUR_GITHUB_REPOSITORY_URL`

2. Open the project in Eclipse IDE.

3. Configure MySQL database credentials in the appropriate `application.properties` files.

4. Start the Eureka Server.

5. Start all microservices:
   - Contractor Service
   - Equipment Service
   - Rental Service
   - Dispatch Service

6. Start the API Gateway.

7. Open the Eureka dashboard:

   `http://localhost:8761`

8. Test the APIs using Postman through:

   `http://localhost:8080`

## Testing

REST APIs are tested using Postman.

The following operations are demonstrated:

- Create contractor records.
- Retrieve contractor details.
- Update contractor information.
- Delete contractor records.
- Access microservices through the API Gateway.

## Innovation and DTI Concepts

This project applies Design Thinking and Innovation concepts.

- **Empathize:** Understand the difficulties faced by construction contractors.
- **Define:** Identify problems in equipment rental and dispatch management.
- **Ideate:** Design a centralized digital equipment rental solution.
- **Prototype:** Develop the application using Spring Boot microservices.
- **Test:** Validate application functionality using Postman.

### Key Innovations

- Modular microservices architecture.
- Centralized API Gateway.
- Automated service discovery.
- Digital contractor and equipment management.
- Integrated rental and dispatch management.

## Future Enhancements

- Online payment integration.
- Real-time equipment tracking.
- Equipment availability notifications.
- Advanced analytics and reporting.
- Mobile application integration.
- Improved authentication and authorization.

## Academic Information

**Course:** SOA Programming and Microservices  
**Course Code:** 24SDCS03R

**Use Case:** PS048 – On-Demand Construction Equipment Rental & Asset Dispatch System

**Team Name:** PS48-S05-01

**Academic Year:** 2026–2027

## Contributors

Add your team members' names and GitHub profiles here.

## License

This project is developed for academic and educational purposes.
