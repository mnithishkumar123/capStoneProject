# Employee Skills Management Service

A Spring Boot 3.x application for managing employee profiles and their skills using MongoDB.

## Technology Stack

- **Spring Boot 3.2.0**
- **MongoDB** (Database)
- **Gradle** (Build Tool)
- **Lombok** (Reducing Boilerplate)
- **Swagger/OpenAPI 3** (API Documentation)
- **Java 21**

## Features

- ✅ Create / Update employees
- ✅ Fetch / Delete employees
- ✅ Advanced Search using dynamic filters
- ✅ Regex-based search
- ✅ Sorting & Pagination
- ✅ Custom structured exceptions
- ✅ Swagger UI for testing

## Prerequisites

- Java 21 or higher
- MongoDB installed and running (default: localhost:27017)
- Gradle (or use the included Gradle Wrapper)

## MongoDB Setup

1. Install MongoDB if not already installed
2. Start MongoDB service:
   ```bash
   # Windows
   net start MongoDB
   
   # Linux/Mac
   sudo systemctl start mongod
   ```
3. The application will automatically create the database `employee_skills_db` on first run

## Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Build the project:
   ```bash
   ./gradlew build
   ```
4. Run the application:
   ```bash
   ./gradlew bootRun
   ```
   Or on Windows:
   ```bash
   gradlew.bat bootRun
   ```

The application will start on `http://localhost:8080`

## API Documentation

Once the application is running, access Swagger UI at:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## API Endpoints

### Create Employee
```
POST /employees
Content-Type: application/json

{
  "employeeId": "EMP1001",
  "firstName": "Rahul",
  "lastName": "Sharma",
  "email": "rahul.sharma@test.com",
  "phone": "9876543210",
  "designation": "Software Engineer",
  "department": "IT",
  "status": "Active",
  "skills": [
    {
      "skillName": "Java",
      "proficiency": "Expert",
      "yearsOfExperience": 3
    }
  ]
}
```

### Update Employee
```
PUT /employees
Content-Type: application/json
(Same body structure as Create)
```

### Get Employee by ID
```
GET /employees/{employeeId}
```

### Delete Employee
```
DELETE /employees/{employeeId}
```

### Advanced Search
```
GET /employees?department=IT&status=Active&designation=Engineer
GET /employees?designation=Manager,Lead,Engineer
GET /employees?firstName=^Ra
GET /employees?lastName=Sharma$
GET /employees?email=.*test.*
GET /employees?sort=firstName,asc
GET /employees?offset=0&limit=20
```

## Validation Rules

- **firstName, lastName**: Not blank
- **email**: Valid email format
- **phone**: Exactly 10 digits
- **department**: IT, HR, Finance, Admin
- **status**: Active, Inactive, Resigned
- **Skills**:
  - **proficiency**: Beginner, Intermediate, Expert
  - **yearsOfExperience**: ≥ 0

## Error Response Format

All errors follow this structure:

```json
{
  "code": "ESMS_CM_40012",
  "reason": "INVALID_DEPARTMENT",
  "status": "400 BAD_REQUEST",
  "timestamp": "2025-08-19T12:18:43.780Z",
  "message": "Department 'ABC' is not recognized.",
  "errors": [
    {
      "effectedValue": "department",
      "detail": "Allowed departments: IT, HR, Finance, Admin",
      "exception": "DepartmentValidationException"
    }
  ]
}
```

## Project Structure

```
src/main/java/com/comcubs/capStoneProject/
├── config/          # Configuration classes (OpenAPI)
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
├── entity/         # MongoDB entity models
├── exception/      # Custom exceptions and handlers
├── repository/     # MongoDB repositories
└── service/        # Business logic layer
```

## Database Structure

The MongoDB collection `employees` stores documents with the following structure:

```json
{
  "_id": "EMP1001",
  "firstName": "Rahul",
  "lastName": "Sharma",
  "email": "rahul.sharma@test.com",
  "phone": "9876543210",
  "designation": "Software Engineer",
  "department": "IT",
  "status": "Active",
  "skills": [
    {
      "skillName": "Java",
      "proficiency": "Expert",
      "yearsOfExperience": 3
    }
  ]
}
```

## Testing

You can test the API using:
1. **Swagger UI** (Recommended): http://localhost:8080/swagger-ui.html
2. **Postman** or any REST client
3. **cURL** commands

## License

This project is part of a Capstone Project.

