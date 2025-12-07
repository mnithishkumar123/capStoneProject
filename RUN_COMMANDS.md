# Commands to Run the Application

## Step-by-Step Commands (Copy and Paste)

### 1. Navigate to Project Directory
```powershell
cd "E:\cap stone project\capStoneProject"
```

### 2. Set JAVA_HOME
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot"
```

### 3. Run the Application
```powershell
.\gradlew.bat bootRun
```

## What to Expect

After running `.\gradlew.bat bootRun`, you should see:

1. **Gradle downloading dependencies** (first time only)
2. **Compiling Java files**
3. **Starting Spring Boot application**
4. **Final message**: `Started CapStoneProjectApplication in X.XXX seconds`

## Once Application Starts

The application will be available at:
- **Base URL**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Get All Employees**: http://localhost:8080/employees

## Quick Test

Open your browser and go to:
```
http://localhost:8080/swagger-ui.html
```

Then:
1. Click on "Employee Management" section
2. Click on `GET /employees`
3. Click "Try it out"
4. Click "Execute"
5. You should see your employee data from MongoDB!

## Stop the Application

Press `Ctrl + C` in the terminal to stop the application.

## Troubleshooting

### If you see "Port 8080 already in use":
Change the port in `src/main/resources/application.properties`:
```properties
server.port=8081
```

### If MongoDB connection fails:
Make sure:
1. MongoDB is running
2. MongoDB Compass can connect
3. Database `employee_skills_db` exists

### If build fails:
Try:
```powershell
.\gradlew.bat clean
.\gradlew.bat bootRun
```

