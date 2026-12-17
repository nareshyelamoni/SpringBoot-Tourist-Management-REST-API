
# Tourist Management REST API

A Spring Boot REST API designed to manage tourist information through complete CRUD operations. This project demonstrates RESTful web services, database integration, layered architecture, custom exception handling, and API testing using Postman.

## Features

- Register new tourists
- Retrieve tourist information by ID
- Retrieve all tourist records
- Update complete tourist information using PUT
- Partially update tourist budget using PATCH
- Delete tourist records by ID
- Custom exception handling for invalid tourist IDs
- HTTP status codes using ResponseEntity
- JSON request and response handling

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Jakarta Persistence API
- Jackson
- Maven
- Postman
- Git and GitHub

## Project Architecture

The application follows a layered architecture to maintain separation of concerns and improve code maintainability.

```text
Client / Postman
       |
       v
REST Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
Database
```

## Project Structure

```text
TouristManagementAPI/
├── src/main/java/com/naresh/TouristManagementAPI/
│   ├── model/
│   │   └── Tourist.java
│   ├── dao/
│   │   └── ITouristRepo.java
│   ├── service/
│   │   ├── ITouristService.java
│   │   └── TouristService.java
│   ├── web/
│   │   └── TouristRestApi.java
│   └── exception/
│       └── TouristNotFoundException.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```

## Tourist Entity

| Field | Data Type | Description |
|---|---|---|
| id | Integer | Unique tourist ID |
| name | String | Tourist name |
| city | String | Tourist city |
| packageType | String | Selected tour package |
| budget | Double | Tourist travel budget |

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | /regTourist | Register a new tourist |
| GET | /getTourist/{id} | Fetch tourist by ID |
| GET | /getAllTourist | Fetch all tourists |
| PUT | /updateTourist | Update complete tourist information |
| PATCH | /updateTourists/{id}/{budget} | Update tourist budget |
| DELETE | /deleteTourists/{id} | Delete tourist by ID |

## API Request and Response Examples

### 1. Register Tourist

**POST** `/regTourist`

Request Body:

```json
{
    "name": "Naresh",
    "city": "Hyderabad",
    "packageType": "Premium",
    "budget": 25000
}
```

Response:

```text
Tourist info register with id 1
```

Status: `201 Created`

### 2. Fetch Tourist by ID

**GET** `/getTourist/1`

Response:

```json
{
    "id": 1,
    "name": "Naresh",
    "city": "Hyderabad",
    "packageType": "Premium",
    "budget": 25000
}
```

Status: `200 OK`

### 3. Fetch All Tourists

**GET** `/getAllTourist`

Returns a JSON array containing all registered tourist records.

Status: `200 OK`

### 4. Update Complete Tourist Information

**PUT** `/updateTourist`

Request Body:

```json
{
    "id": 1,
    "name": "Naresh",
    "city": "Bangalore",
    "packageType": "Luxury",
    "budget": 35000
}
```

Updates all editable fields of an existing tourist.

Status: `200 OK`

### 5. Partially Update Tourist Budget

**PATCH** `/updateTourists/1/45000`

Updates only the budget of the specified tourist without modifying other fields.

Status: `200 OK`

### 6. Delete Tourist

**DELETE** `/deleteTourists/1`

Deletes the tourist record associated with the specified ID.

Status: `200 OK`

## Exception Handling

The application uses a custom exception called `TouristNotFoundException` to handle cases where a tourist record does not exist.

Example error response:

```text
Tourist with given id not found
```

## Installation and Setup

### Prerequisites

- Java JDK compatible with the project
- Maven
- Configured database
- Postman
- Eclipse or IntelliJ IDEA

### Step 1: Clone the Repository

```bash
git clone https://github.com/nareshyelamoni/SpringBoot-Tourist-Management-REST-API.git
```

### Step 2: Navigate to the Project

```bash
cd SpringBoot-Tourist-Management-REST-API
```

### Step 3: Configure the Database

Update the database connection settings in:

```text
src/main/resources/application.properties
```

Configure the database URL, username, password, and required JPA properties.

Do not commit sensitive database credentials to GitHub.

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Default application URL:

```text
http://localhost:8080
```

### Step 5: Test the APIs

Use Postman to test the available REST API endpoints.

For POST and PUT requests, select Body, raw, and JSON.

## API Testing

The following operations have been tested using Postman:

- [x] POST - Register Tourist
- [x] GET - Fetch Tourist by ID
- [x] GET - Fetch All Tourists
- [x] PUT - Complete Update
- [x] PATCH - Partial Update
- [x] DELETE - Delete Tourist

## Key Learning Outcomes

Through this project, I gained practical experience in:

- Developing RESTful APIs using Spring Boot
- Implementing complete CRUD operations
- Understanding the difference between PUT and PATCH
- Working with Spring Data JPA repository methods
- Implementing layered application architecture
- Handling custom exceptions
- Managing HTTP responses using ResponseEntity
- Working with JSON serialization and deserialization
- Testing REST APIs using Postman

## Future Enhancements

- Bean Validation using Jakarta Validation
- Global Exception Handling using @RestControllerAdvice
- DTO implementation
- Swagger and OpenAPI documentation
- Pagination and sorting
- Spring Security integration
- JWT-based authentication and authorization
- Microsoft SQL Server integration
- ReactJS frontend integration
- Unit and integration testing
- Docker containerization
- CI/CD pipeline integration

## Author

**Yelamoni Naresh**

Aspiring Java Backend / Full Stack Developer

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)

---

Developed as part of my hands-on Java Backend Development learning journey.
