# Port 8080 Already in Use - Fixed! ✅

## Problem
Port 8080 was already in use by another application.

## Solution Applied
Changed the application port from **8080** to **8081** in `application.properties`.

## New URLs

After running the application, use these URLs:

- **Base URL**: http://localhost:8081
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **Get All Employees**: http://localhost:8081/employees
- **API Docs**: http://localhost:8081/api-docs

## Run the Application Again

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot"
.\gradlew.bat bootRun
```

## What to Expect

You should now see:
```
Started CapStoneProjectApplication in X.XXX seconds
```

Then access: **http://localhost:8081/swagger-ui.html**

## Alternative: Free Port 8080

If you prefer to use port 8080, you can:

1. **Find what's using port 8080:**
   ```powershell
   netstat -ano | findstr :8080
   ```

2. **Kill the process** (replace PID with the number from step 1):
   ```powershell
   taskkill /PID <PID> /F
   ```

3. **Change port back to 8080** in `application.properties`:
   ```properties
   server.port=8080
   ```

But using port 8081 is easier and works immediately! ✅

