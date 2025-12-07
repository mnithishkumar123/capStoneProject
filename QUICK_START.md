# Quick Start Guide

## Your MongoDB Setup ✅
- **Database**: `employee_skills_db`
- **Collection**: `employees`
- **Connection**: `localhost:27017`

## How to Run the Application

### Method 1: Using Gradle (Recommended)

1. **Set JAVA_HOME** (if not already set):
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot"
   ```

2. **Run the application**:
   ```powershell
   .\gradlew.bat bootRun
   ```

3. **Wait for startup** - You should see:
   ```
   Started CapStoneProjectApplication in X.XXX seconds
   ```

### Method 2: Using IDE (Eclipse/IntelliJ IDEA)

1. Open the project in your IDE
2. Set JAVA_HOME to: `C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot`
3. Right-click on `CapStoneProjectApplication.java`
4. Select "Run" or "Debug"

### Method 3: After Building JAR

If build succeeds:
```powershell
java -jar build\libs\capStoneProject-1.0.0.jar
```

## Verify Application is Running

1. **Check the console** - Should show "Started CapStoneProjectApplication"
2. **Open browser** and go to:
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - API Test: http://localhost:8080/employees

## Test the API

### Using Swagger UI (Easiest)
1. Go to: http://localhost:8080/swagger-ui.html
2. Click on "Employee Management" section
3. Try `GET /employees` - Click "Try it out" → "Execute"
4. You should see your employee data from MongoDB!

### Using Browser
- Get all employees: http://localhost:8080/employees
- Get specific employee: http://localhost:8080/employees/EMP1001

### Using PowerShell (curl)
```powershell
# Get all employees
Invoke-WebRequest -Uri http://localhost:8080/employees | Select-Object -ExpandProperty Content

# Get specific employee
Invoke-WebRequest -Uri http://localhost:8080/employees/EMP1001 | Select-Object -ExpandProperty Content
```

## Troubleshooting

### Port 8080 Already in Use
If you get "Port 8080 is already in use":
1. Find the process: `netstat -ano | findstr :8080`
2. Kill the process, or
3. Change port in `application.properties`:
   ```properties
   server.port=8081
   ```

### MongoDB Connection Error
Make sure:
1. MongoDB is running
2. MongoDB Compass can connect to `localhost:27017`
3. Database `employee_skills_db` exists

### Build Errors
If build fails:
1. Clean: `.\gradlew.bat clean`
2. Stop daemon: `.\gradlew.bat --stop`
3. Try again: `.\gradlew.bat bootRun`

## Expected Behavior

When you run `GET /employees`, you should see JSON response with all employees from your MongoDB collection.

If the collection is empty, the `DataSeeder` will automatically populate it with 10 sample employees on first run!

## Next Steps After Running

1. ✅ Application running on http://localhost:8080
2. ✅ Test via Swagger UI
3. ✅ Try creating a new employee via POST
4. ✅ Test advanced search features
5. ✅ Test update and delete operations

