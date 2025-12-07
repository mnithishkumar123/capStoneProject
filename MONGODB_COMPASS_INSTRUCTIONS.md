# How to Import Sample Data into MongoDB Compass

## Option 1: Using MongoDB Compass UI (Recommended)

### Step 1: Connect to MongoDB
1. Open MongoDB Compass
2. Connect to your MongoDB instance (default: `mongodb://localhost:27017`)
3. If prompted, click "Connect"

### Step 2: Create Database and Collection
1. Click "CREATE DATABASE" button
2. Database Name: `employee_skills_db`
3. Collection Name: `employees`
4. Click "Create Database"

### Step 3: Import Sample Data
1. Click on the `employee_skills_db` database
2. Click on the `employees` collection
3. Click the "ADD DATA" button (top right)
4. Select "Insert Document"
5. Copy and paste the JSON documents from `mongodb-sample-data.json` one by one, OR:
   - Click "Insert Document" multiple times
   - Paste each employee document individually

### Alternative: Import All at Once
1. In the `employees` collection, click "ADD DATA"
2. Select "Insert Document"
3. Click the "{}" icon to switch to JSON view
4. Copy the entire array from `mongodb-sample-data.json`
5. Remove the outer array brackets `[` and `]`
6. Paste each document separately, or use the "Paste JSON" feature

## Option 2: Using MongoDB Shell (mongosh)

If you prefer using the command line:

1. Open a terminal/command prompt
2. Navigate to your project directory
3. Run:
   ```bash
   mongosh
   ```
4. Switch to the database:
   ```javascript
   use employee_skills_db
   ```
5. Insert the sample data (you'll need to format it as MongoDB insert commands)

## Option 3: Automatic Seeding (Easiest)

The application includes a `DataSeeder` class that will automatically populate the database when you first run the application:

1. Make sure MongoDB is running
2. Run the Spring Boot application:
   ```bash
   ./gradlew bootRun
   ```
   Or on Windows:
   ```bash
   gradlew.bat bootRun
   ```
3. The seeder will automatically insert 10 sample employees on first startup
4. Check MongoDB Compass to see the data

## Sample Employee Document Structure

Each employee document should look like this:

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
    },
    {
      "skillName": "Spring Boot",
      "proficiency": "Expert",
      "yearsOfExperience": 2
    }
  ]
}
```

## Verify Data Import

After importing, you should see:
- **10 employees** in the collection
- Employees from different departments: IT, HR, Finance, Admin
- Employees with different statuses: Active, Inactive, Resigned
- Various skills with different proficiency levels

## Testing the API

Once data is imported, test the API endpoints:

1. **Get all employees**: `GET http://localhost:8080/employees`
2. **Get employee by ID**: `GET http://localhost:8080/employees/EMP1001`
3. **Search by department**: `GET http://localhost:8080/employees?department=IT`
4. **Search with regex**: `GET http://localhost:8080/employees?firstName=^Ra`
5. **Use Swagger UI**: `http://localhost:8080/swagger-ui.html`

