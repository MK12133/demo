# Task Management REST API

A secure and scalable RESTful API built with Spring Boot for managing tasks with JWT-based authentication and role-based access control.

[![Java](https://img.shields.io/badge/Java-17-orange.svg)]([https://www.oracle.com/jav](https://www.oracle.com/jav)a/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 📋 Table of Contents

- [Features](#features)
- [Demo](#demo)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Configuration](#configuration)
- [API Documentation](#api-documentation)
- [Usage Examples](#usage-examples)
- [Project Structure](#project-structure)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)

## ✨ Features

- 🔐 **JWT Authentication** - Secure token-based authentication system
- 👤 **User Management** - User registration and login functionality
- ✅ **Task CRUD Operations** - Create, read, update, and delete tasks
- 🔍 **Advanced Filtering** - Filter tasks by status and priority
- 🛡️ **Spring Security** - Role-based access control and endpoint protection
- 🗄️ **MySQL Integration** - Robust database integration with JPA/Hibernate
- ✔️ **Input Validation** - Request validation with meaningful error messages
- 🚨 **Global Exception Handling** - Centralized error handling with custom responses
- 📝 **Comprehensive Documentation** - Complete API documentation and setup guides

## 🎥 Demo

[Watch the demo video](YOUR_VIDEO_LINK_HERE) to see the API in action!

**Quick Demo:**
- User registration and authentication
- Creating and managing tasks
- Filtering tasks by status and priority
- Complete CRUD operations with JWT security

## 🛠️ Tech Stack

**Backend:**
- **Java 17** - Programming language
- **Spring Boot 3.2.0** - Application framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database operations
- **Hibernate** - ORM framework

**Database:**
- **MySQL 8.0** - Primary database
- **PostgreSQL** - Alternative database support

**Security:**
- **JWT (JSON Web Tokens)** - Stateless authentication
- **BCrypt** - Password encryption

**Build Tools:**
- **Maven** - Dependency management and build automation

**Testing:**
- **Postman** - API testing and documentation
- **JUnit** - Unit testing
- **Spring Boot Test** - Integration testing

## 🚀 Getting Started

### Prerequisites

Ensure you have the following installed:

- **Java 17 or higher**
  ```bash
  java -version
  ```

- **Maven 3.6+**
  ```bash
  mvn -version
  ```

- **MySQL 8.0+** or **PostgreSQL 12+**
  ```bash
  mysql --version
  # or
  psql --version
  ```

- **Git**
  ```bash
  git --version
  ```

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/task-management-api.git
   cd task-management-api
   ```

2. **Create MySQL database**
   ```bash
   mysql -u root -p
   ```
   ```sql
   CREATE DATABASE task_management_db;
   EXIT;
   ```

3. **Configure database credentials**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=YOUR_USERNAME
   spring.datasource.password=YOUR_PASSWORD
   ```

4. **Build the project**
   ```bash
   mvn clean install
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start at `http://localhost:8080`

### Configuration

#### application.properties

```properties
# Server Configuration
server.port=8080

# MySQL Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/task_management_db?allowPublicKeyRetrieval=true&useSSL=false
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# JWT Configuration
app.jwt.secret=YOUR_SECRET_KEY_HERE
app.jwt.expiration=86400000
```

**For PostgreSQL:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/task_management_db
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Authentication Endpoints

#### 1. Register User
```http
POST /api/auth/signup
Content-Type: application/json

{
  "username": "johndoe",
  "email": "john@example.com",
  "password": "password123",
  "fullName": "John Doe"
}
```

**Response:**
```json
{
  "message": "User registered successfully!"
}
```

#### 2. Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "johndoe",
  "password": "password123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "johndoe",
  "email": "john@example.com",
  "roles": ["USER"]
}
```

### Task Endpoints (Requires Authentication)

**Note:** All task endpoints require the JWT token in the Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

#### 3. Create Task
```http
POST /api/tasks
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Complete Project Documentation",
  "description": "Write comprehensive README and API docs",
  "status": "TODO",
  "priority": "HIGH",
  "dueDate": "2024-12-31T23:59:59"
}
```

**Response:**
```json
{
  "id": 1,
  "title": "Complete Project Documentation",
  "description": "Write comprehensive README and API docs",
  "status": "TODO",
  "priority": "HIGH",
  "dueDate": "2024-12-31T23:59:59",
  "createdAt": "2024-02-14T10:30:00",
  "updatedAt": "2024-02-14T10:30:00"
}
```

#### 4. Get All Tasks
```http
GET /api/tasks
Authorization: Bearer <token>
```

#### 5. Get Task by ID
```http
GET /api/tasks/{id}
Authorization: Bearer <token>
```

#### 6. Filter Tasks by Status
```http
GET /api/tasks/status/{status}
Authorization: Bearer <token>
```

**Available Status Values:** `TODO`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`

#### 7. Filter Tasks by Priority
```http
GET /api/tasks/priority/{priority}
Authorization: Bearer <token>
```

**Available Priority Values:** `LOW`, `MEDIUM`, `HIGH`, `URGENT`

#### 8. Update Task
```http
PUT /api/tasks/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Updated Title",
  "status": "IN_PROGRESS",
  "priority": "URGENT"
}
```

#### 9. Delete Task
```http
DELETE /api/tasks/{id}
Authorization: Bearer <token>
```

**Response:**
```json
{
  "message": "Task deleted successfully"
}
```

## 💻 Usage Examples

### Using cURL

**Register a user:**
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "test123",
    "fullName": "Test User"
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "test123"
  }'
```

**Create a task:**
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "title": "Sample Task",
    "description": "This is a test task",
    "status": "TODO",
    "priority": "MEDIUM"
  }'
```

**Get all tasks:**
```bash
curl -X GET http://localhost:8080/api/tasks \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

### Using Postman

1. Import the Postman collection from `postman/Task-Management-API.postman_collection.json`
2. Set the `baseUrl` variable to `http://localhost:8080`
3. Run the "Login" request to automatically save the JWT token
4. All subsequent requests will use the saved token

### Architecture

The application follows a layered architecture:

- **Controller Layer**: Handles HTTP requests and responses
- **Service Layer**: Contains business logic
- **Repository Layer**: Manages database operations
- **Model Layer**: Defines entity classes
- **Security Layer**: Manages authentication and authorization
- **DTO Layer**: Data transfer objects for API communication


### Testing with Postman

1. Import the Postman collection
2. Run the collection tests
3. View test results in Postman

### Manual Testing Checklist

- [ ] User registration with valid data
- [ ] User registration with duplicate username/email
- [ ] User login with correct credentials
- [ ] User login with incorrect credentials
- [ ] Create task with authentication
- [ ] Create task without authentication (should fail)
- [ ] Get all tasks
- [ ] Get task by ID
- [ ] Update task
- [ ] Delete task
- [ ] Filter tasks by status
- [ ] Filter tasks by priority

## 🗄️ Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
```

### Tasks Table
```sql
CREATE TABLE tasks (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(1000),
    status VARCHAR(50) NOT NULL,
    priority VARCHAR(50) NOT NULL,
    due_date TIMESTAMP,
    user_id BIGINT NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

### User Roles Table
```sql
CREATE TABLE user_roles (
    user_id BIGINT,
    role VARCHAR(50),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

## 🔐 Security Features

- **JWT Authentication**: Stateless token-based authentication
- **Password Encryption**: BCrypt hashing algorithm
- **Role-Based Access Control**: User roles and permissions
- **CORS Configuration**: Cross-Origin Resource Sharing enabled
- **Session Management**: Stateless session policy
- **Input Validation**: Request validation with error messages
- **SQL Injection Prevention**: Parameterized queries via JPA
  
## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

⭐ **Star this repository if you found it helpful!**
