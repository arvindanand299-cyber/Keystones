# Keystones – Backend Management System

A backend application built using **Java 21 and Spring Boot** to manage customers, technicians, work orders, notifications, and site information through secure REST APIs.

## Overview

Keystones provides backend services for managing operational workflows with secure authentication, role-based authorization, and MySQL database integration.

## Key Features

- **Authentication:** User registration, login, and logout using JWT.
- **Authorization:** Role-based access for Admin, Manager, Dispatcher, Technician, and Customer.
- **Customer Management:** Manage customer information.
- **Technician Management:** Manage technician records and details.
- **Work Order Management:** Handle work orders and work history.
- **Notification Service:** Manage application notifications.
- **Email Service:** Email-related functionality.
- **Password Recovery:** Forgot-password and reset-password functionality.

## Technology Stack

| Category | Technologies |
|---|---|
| Language | Java 21 |
| Backend | Spring Boot |
| Security | Spring Security, JWT |
| Database | MySQL |
| ORM | Hibernate, Spring Data JPA |
| Build Tool | Maven |
| API Architecture | REST APIs |

## Project Structure

```text
src/main/java/com/zidio/keystones/
├── controller/
├── dto/
├── entity/
├── enums/
├── repository/
├── security/
└── service/
```

## Authentication API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/user_auth/register | User registration |
| POST | /api/user_auth/login | User login |
| POST | /api/user_auth/logout | User logout |
| POST | /api/user_auth/forgot-password | Forgot password |
| POST | /api/user_auth/reset-password | Reset password |

## Database

The application uses MySQL for persistent data storage and Spring Data JPA with Hibernate for database operations.

## Getting Started

### Prerequisites

- Java 21
- MySQL 8+
- Maven
- Git

### Installation

1. Clone the repository:

```bash
git clone https://github.com/arvindanand299-cyber/Keystones.git
```

2. Open the project directory:

```bash
cd Keystones
```

3. Create a MySQL database:

```sql
CREATE DATABASE key_stones;
```

4. Configure your environment variables:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
MAIL_USERNAME=your_email
MAIL_PASSWORD=your_email_app_password
JWT_SECRET=your_secure_jwt_secret
```

5. Configure `application.yaml` to read these environment variables.

6. Run the application:

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## API Testing

API endpoints can be tested using Thunder Client or Postman.

## Author

**Arvind Anand**

GitHub: [arvindanand299-cyber](https://github.com/arvindanand299-cyber)

---

*Developed using Java, Spring Boot, Spring Security, JWT, and MySQL.*
