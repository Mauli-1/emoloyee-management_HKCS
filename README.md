# Employee Management System API

A Spring Boot REST API project for managing employee records using MongoDB.
This project allows users to perform CRUD (Create, Read, Update, Delete) operations on employee data.

---

# Features

* Add New Employee
* View All Employees
* Get Employee By ID
* Update Employee Details
* Delete Employee
* RESTful APIs
* MongoDB Database Integration
* Layered Architecture
* Maven Project Structure

---

# Technologies Used

* Java 17
* Spring Boot
* Spring Web
* Spring Data MongoDB
* MongoDB
* Maven
* Lombok
* Validation API

---

# Project Structure

```bash
Employee-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/employeemanagement/
│   │   │
│   │   ├── controller/
│   │   │   └── EmployeeController.java
│   │   │
│   │   ├── service/
│   │   │   └── EmployeeService.java
│   │   │
│   │   ├── repository/
│   │   │   └── EmployeeRepository.java
│   │   │
│   │   ├── entity/
│   │   │   └── Employee.java
│   │   │
│   │   └── EmployeeManagementApiApplication.java
│   │
│   └── resources/
│       └── application.properties
│
├── pom.xml
├── README.md
└── mvnw
```

---

# ⚙️ Setup Instructions

## Clone Repository

```bash
git clone https://github.com/your-username/employee-management-system.git
```

---

## Configure MongoDB

Add the following configuration inside `application.properties`

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/employeedb
spring.data.mongodb.database=employeedb
server.port=8080
```

---

## Run The Application

```bash
mvn spring-boot:run
```

OR run:

```text
EmployeeManagementApiApplication.java
```

---

# API Endpoints

## Add Employee

```http
POST /employee
```

### Request Body

```json
{
  "name": "Dnyaneshwar",
  "email": "dnyaneshwar@gmail.com",
  "department": "IT",
  "salary": 50000
}
```

---

## Get All Employees

```http
GET /employee
```

---

## Get Employee By ID

```http
GET /employee/{id}
```

---

## Update Employee

```http
PUT /employee/{id}
```

---

## Delete Employee

```http
DELETE /employee/{id}
```

---

# Testing APIs

You can test APIs using:

* Postman
* Thunder Client
* Swagger UI



# Author

Dnyaneshwar Pawar


# License

This project is developed for educational and internship purposes.
