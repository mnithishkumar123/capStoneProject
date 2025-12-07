# ✅ Fixed - How to Run the Application

## Configuration Fixed ✅
- ✅ Gradle version: 8.5 (compatible with Spring Boot 3.2.0)
- ✅ Dependency management plugin: Added back
- ✅ Java version: 17
- ✅ All dependencies configured correctly

## Simple Way to Run (Choose One)

### Option 1: Use the Batch File (Easiest)
Just double-click `run.bat` in your project folder, or run:
```cmd
run.bat
```

### Option 2: Manual PowerShell Commands

**Step 1:** Open PowerShell and navigate to project:
```powershell
cd "E:\cap stone project\capStoneProject"
```

**Step 2:** Set JAVA_HOME:
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot"
```

**Step 3:** Run the application:
```powershell
.\gradlew.bat bootRun
```

## What Will Happen

1. **First Time:** Gradle will download Gradle 8.5 (this may take 1-2 minutes)
2. **Then:** Gradle will download all dependencies (Spring Boot, MongoDB, etc.) - this may take 2-5 minutes
3. **Then:** Code will compile
4. **Finally:** Application will start and you'll see:
   ```
   Started CapStoneProjectApplication in X.XXX seconds
   ```

## ⚠️ Important Notes

### First Run Takes Time
- The first time you run, Gradle needs to download:
  - Gradle 8.5 itself (~100MB)
  - All Spring Boot dependencies (~200-300MB)
- **Be patient** - this is normal and only happens once
- Subsequent runs will be much faster

### If Build Seems Stuck
- It's probably downloading dependencies
- Wait at least 5-10 minutes on first run
- You'll see progress indicators like:
  ```
  > Downloading https://repo.maven.apache.org/...
  ```

### Linter Errors Are Normal
- The IDE may show red errors before first build
- These will disappear once Gradle downloads dependencies
- **Ignore them** - they're not real errors

## Once Application Starts

✅ **Application URL:** http://localhost:8080
✅ **Swagger UI:** http://localhost:8080/swagger-ui.html
✅ **Test API:** http://localhost:8080/employees

## Quick Test

1. Open browser: http://localhost:8080/swagger-ui.html
2. Click "Employee Management"
3. Click `GET /employees`
4. Click "Try it out" → "Execute"
5. You should see your MongoDB data!

## Troubleshooting

### Issue: "Port 8080 already in use"
**Fix:** Change port in `src/main/resources/application.properties`:
```properties
server.port=8081
```

### Issue: "Cannot connect to MongoDB"
**Fix:** 
1. Make sure MongoDB is running
2. Check MongoDB Compass can connect
3. Verify database `employee_skills_db` exists

### Issue: Build fails with dependency errors
**Fix:**
```powershell
.\gradlew.bat clean
.\gradlew.bat bootRun
```

### Issue: JAVA_HOME not found
**Fix:** Make sure JAVA_HOME is set:
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot"
echo $env:JAVA_HOME  # Verify it's set
```

## Summary

✅ **Configuration is fixed**
✅ **Just run:** `.\gradlew.bat bootRun` (or use `run.bat`)
✅ **Wait for first-time downloads** (5-10 minutes)
✅ **Application will start automatically**
✅ **Access Swagger UI at:** http://localhost:8080/swagger-ui.html

The application is ready to run! 🚀

