# How to Run the Employee Skills Management Service

## Prerequisites Check
✅ MongoDB is running on `localhost:27017`
✅ Database `employee_skills_db` exists
✅ Collection `employees` exists

## Step-by-Step Instructions

### Step 1: Build the Project
First, build the project to download all dependencies and compile the code:

**On Windows (PowerShell/Command Prompt):**
```bash
gradlew.bat build
```

**On Linux/Mac:**
```bash
./gradlew build
```

This will:
- Download all required dependencies
- Compile the Java code
- Run tests (if any)
- Create the executable JAR file

### Step 2: Run the Application

**On Windows:**
```bash
gradlew.bat bootRun
```

**On Linux/Mac:**
```bash
./gradlew bootRun
```

**Alternative: Run the JAR file directly**
```bash
java -jar build/libs/capStoneProject-1.0.0.jar
```

### Step 3: Verify Application is Running

You should see output like:
```
Started CapStoneProjectApplication in X.XXX seconds
```

The application will start on: **http://localhost:8080**

### Step 4: Access Swagger UI

Open your browser and go to:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs (JSON)**: http://localhost:8080/api-docs

### Step 5: Test the API

#### Option 1: Using Swagger UI (Easiest)
1. Open http://localhost:8080/swagger-ui.html
2. Click on "Employee Management" section
3. Try the endpoints:
   - `GET /employees` - Get all employees
   - `GET /employees/{employeeId}` - Get employee by ID (try EMP1001)

#### Option 2: Using Browser
- Get all employees: http://localhost:8080/employees
- Get employee by ID: http://localhost:8080/employees/EMP1001

#### Option 3: Using cURL (Command Line)
```bash
# Get all employees
curl http://localhost:8080/employees

# Get employee by ID
curl http://localhost:8080/employees/EMP1001

# Search by department
curl "http://localhost:8080/employees?department=IT"
```

## Troubleshooting

### Issue: Port 8080 already in use
**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue: Cannot connect to MongoDB
**Solution:** 
1. Make sure MongoDB is running
2. Check MongoDB connection string in `application.properties`
3. Verify MongoDB is accessible at `localhost:27017`

### Issue: Build fails
**Solution:**
1. Make sure Java 21 is installed: `java -version`
2. Clean and rebuild: `gradlew.bat clean build`

### Issue: Dependencies not downloading
**Solution:**
1. Check internet connection
2. Try: `gradlew.bat build --refresh-dependencies`

## Quick Test Commands

After the application starts, test these endpoints:

```bash
# 1. Get all employees
curl http://localhost:8080/employees

# 2. Get specific employee
curl http://localhost:8080/employees/EMP1001

# 3. Search by department
curl "http://localhost:8080/employees?department=IT"

# 4. Search with regex (first name starting with "Ra")
curl "http://localhost:8080/employees?firstName=^Ra"

# 5. Search with sorting
curl "http://localhost:8080/employees?sort=firstName,asc"

# 6. Search with pagination
curl "http://localhost:8080/employees?offset=0&limit=5"
```

## Expected Response Example

When you call `GET /employees/EMP1001`, you should see:
```json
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

## Next Steps

1. ✅ Application is running
2. ✅ Test endpoints via Swagger UI
3. ✅ Verify data is accessible
4. ✅ Try advanced search features
5. ✅ Test create/update/delete operations

