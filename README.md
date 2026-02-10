# Bonus Question: User Profile Management API

## Project Description
A comprehensive RESTful API for user profile management with custom response wrapper built with Spring Boot.


## Project Structure
```
src/main/java/com/user/bonususerprofileapi/
├── controller/
│   └── user/
│       └── UserProfileController.java
├── model/
│   ├── user/
│   │   └── UserProfile.java
│   └── response/
│       └── ApiResponse.java
└── BonusUserprofileApiApplication.java
```


1. The application will start on `http://localhost:8080`

## API Response Format

All endpoints return responses wrapped in the `ApiResponse` structure:

```json
{
  "success": true,
  "message": "Operation description",
  "data": { ... }
}
```

### Success Response Example
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer",
    "active": true
  }
}
```

### Error Response Example
```json
{
  "success": false,
  "message": "User profile not found with ID: 999",
  "data": null
}
```

---

## API Endpoints

### 1. Get All Users
- **URL:** `/api/users`
- **Method:** `GET`
- **Status Code:** `200 OK`

**Sample Response:**
```json
{
  "success": true,
  "message": "Retrieved all user profiles successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about Java and Spring Boot",
      "active": true
    }
  ]
}
```

---

### 2. Get User by ID
- **URL:** `/api/users/{userId}`
- **Method:** `GET`
- **Status Codes:** `200 OK` or `404 NOT FOUND`

**Sample Request:**
```
GET http://localhost:8080/api/users/1
```

**Sample Response (Success):**
```json
{
  "success": true,
  "message": "User profile retrieved successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer passionate about Java and Spring Boot",
    "active": true
  }
}
```

**Sample Response (Not Found):**
```json
{
  "success": false,
  "message": "User profile not found with ID: 999",
  "data": null
}
```

---

### 3. Search User by Username
- **URL:** `/api/users/search/username/{username}`
- **Method:** `GET`
- **Status Codes:** `200 OK` or `404 NOT FOUND`

**Sample Request:**
```
GET http://localhost:8080/api/users/search/username/john_doe
```

**Sample Response:**
```json
{
  "success": true,
  "message": "User found with username: john_doe",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer passionate about Java and Spring Boot",
    "active": true
  }
}
```

---

### 4. Search Users by Country
- **URL:** `/api/users/search/country/{country}`
- **Method:** `GET`
- **Status Code:** `200 OK`

**Sample Request:**
```
GET http://localhost:8080/api/users/search/country/USA
```

**Sample Response:**
```json
{
  "success": true,
  "message": "Found 3 user(s) from USA",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about Java and Spring Boot",
      "active": true
    },
    {
      "userId": 5,
      "username": "alex_brown",
      "email": "alex@example.com",
      "fullName": "Alex Brown",
      "age": 35,
      "country": "USA",
      "bio": "Full-stack developer with 10 years experience",
      "active": true
    }
  ]
}
```

---

### 5. Search Users by Age Range
- **URL:** `/api/users/search/age-range?min={min}&max={max}`
- **Method:** `GET`
- **Status Code:** `200 OK`

**Sample Request:**
```
GET http://localhost:8080/api/users/search/age-range?min=25&max=30
```

**Sample Response:**
```json
{
  "success": true,
  "message": "Found 5 user(s) in age range 25-30",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about Java and Spring Boot",
      "active": true
    }
  ]
}
```

---

### 6. Get Active Users
- **URL:** `/api/users/active`
- **Method:** `GET`
- **Status Code:** `200 OK`

**Sample Response:**
```json
{
  "success": true,
  "message": "Retrieved 6 active user(s)",
  "data": [
    // List of active users
  ]
}
```

---

### 7. Get Inactive Users
- **URL:** `/api/users/inactive`
- **Method:** `GET`
- **Status Code:** `200 OK`

**Sample Response:**
```json
{
  "success": true,
  "message": "Retrieved 2 inactive user(s)",
  "data": [
    // List of inactive users
  ]
}
```

---

### 8. Create New User
- **URL:** `/api/users`
- **Method:** `POST`
- **Status Codes:** `201 CREATED` or `409 CONFLICT`
- **Content-Type:** `application/json`

**Sample Request:**
```json
POST http://localhost:8080/api/users
Content-Type: application/json

{
  "username": "new_user",
  "email": "newuser@example.com",
  "fullName": "New User",
  "age": 30,
  "country": "France",
  "bio": "Cloud engineer and DevOps specialist",
  "active": true
}
```

**Sample Response (Success):**
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 9,
    "username": "new_user",
    "email": "newuser@example.com",
    "fullName": "New User",
    "age": 30,
    "country": "France",
    "bio": "Cloud engineer and DevOps specialist",
    "active": true
  }
}
```

**Sample Response (Username Exists):**
```json
{
  "success": false,
  "message": "Username 'john_doe' already exists",
  "data": null
}
```

---

### 9. Update User Profile
- **URL:** `/api/users/{userId}`
- **Method:** `PUT`
- **Status Codes:** `200 OK` or `404 NOT FOUND`
- **Content-Type:** `application/json`

**Sample Request:**
```json
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
  "username": "john_doe_updated",
  "email": "john.updated@example.com",
  "fullName": "John Doe",
  "age": 29,
  "country": "USA",
  "bio": "Senior software developer",
  "active": true
}
```

**Sample Response:**
```json
{
  "success": true,
  "message": "User profile updated successfully",
  "data": {
    "userId": 1,
    "username": "john_doe_updated",
    "email": "john.updated@example.com",
    "fullName": "John Doe",
    "age": 29,
    "country": "USA",
    "bio": "Senior software developer",
    "active": true
  }
}
```

---

### 10. Activate User
- **URL:** `/api/users/{userId}/activate`
- **Method:** `PATCH`
- **Status Codes:** `200 OK` or `404 NOT FOUND`

**Sample Request:**
```
PATCH http://localhost:8080/api/users/4/activate
```

**Sample Response:**
```json
{
  "success": true,
  "message": "User profile activated successfully",
  "data": {
    "userId": 4,
    "username": "sara_wilson",
    "email": "sara@example.com",
    "fullName": "Sara Wilson",
    "age": 29,
    "country": "Australia",
    "bio": "DevOps engineer and cloud architect",
    "active": true
  }
}
```

---

### 11. Deactivate User
- **URL:** `/api/users/{userId}/deactivate`
- **Method:** `PATCH`
- **Status Codes:** `200 OK` or `404 NOT FOUND`

**Sample Request:**
```
PATCH http://localhost:8080/api/users/1/deactivate
```

**Sample Response:**
```json
{
  "success": true,
  "message": "User profile deactivated successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "age": 28,
    "country": "USA",
    "bio": "Software developer passionate about Java and Spring Boot",
    "active": false
  }
}
```

---

### 12. Delete User
- **URL:** `/api/users/{userId}`
- **Method:** `DELETE`
- **Status Codes:** `200 OK` or `404 NOT FOUND`

**Sample Request:**
```
DELETE http://localhost:8080/api/users/8
```

**Sample Response (Success):**
```json
{
  "success": true,
  "message": "User profile deleted successfully",
  "data": null
}
```

**Sample Response (Not Found):**
```json
{
  "success": false,
  "message": "User profile not found with ID: 999",
  "data": null
}
```

---

## Sample User Data

The application initializes with 8 sample users:

1. **john_doe** - 28, USA, Active
2. **jane_smith** - 32, Canada, Active
3. **mike_johnson** - 25, UK, Active
4. **sara_wilson** - 29, Australia, Inactive
5. **alex_brown** - 35, USA, Active
6. **emma_davis** - 27, Germany, Active
7. **chris_lee** - 31, Singapore, Inactive
8. **lisa_taylor** - 26, USA, Active

---

## Key Features

### Custom Response Wrapper
All endpoints return a consistent response format with:
- **success**: `true` for successful operations, `false` for errors
- **message**: Descriptive message about the operation result
- **data**: The actual data (user profile, list of users, or null)

### Generic Type Support
```java
ApiResponse<UserProfile>        // Single user
ApiResponse<List<UserProfile>>  // Multiple users
ApiResponse<Void>               // No data (for delete)
```

### Username Uniqueness Check
When creating a new user, the system checks if the username already exists and returns a `409 CONFLICT` error if it does.

### Smart Status Messages
Messages dynamically include relevant information:
- "Found 3 user(s) from USA"
- "Retrieved 6 active user(s)"
- "User profile activated successfully"

### Activate/Deactivate Logic
- Activating an already active user returns a success message
- Deactivating an already inactive user returns a success message
- Both provide clear feedback to the client

---

## HTTP Status Codes Used

| Code | Meaning | Used For |
|------|---------|----------|
| **200 OK** | Success | GET, PUT, PATCH, DELETE |
| **201 CREATED** | Resource created | POST (create user) |
| **404 NOT FOUND** | Resource not found | Any operation on non-existent user |
| **409 CONFLICT** | Duplicate resource | POST with existing username |

---

## Testing Guide

### Basic CRUD
```
POST /api/users                 // Create
GET /api/users/1                // Read
PUT /api/users/1                // Update
DELETE /api/users/1             // Delete
```

### Search Operations
```
GET /api/users/search/username/john_doe
GET /api/users/search/country/USA
GET /api/users/search/age-range?min=25&max=30
GET /api/users/active
GET /api/users/inactive
```

### Activation Management
```
PATCH /api/users/1/activate
PATCH /api/users/1/deactivate
```

---

## Response Wrapper Benefits

1. **Consistency**: All endpoints return the same structure
2. **Error Handling**: Clear success/failure indication
3. **Messages**: Descriptive feedback for every operation
4. **Frontend Friendly**: Easy to parse and display
5. **Professional**: Industry-standard API design

---
SCREENSHOTS FOR OUTPUT

---
<img width="1732" height="903" alt="Screenshot 2026-02-09 215652" src="https://github.com/user-attachments/assets/bec83968-c561-4b61-9521-39a36d014bbe" />

---
<img width="1795" height="675" alt="Screenshot 2026-02-09 215731" src="https://github.com/user-attachments/assets/a2c24458-332a-439a-afb2-d9bb41b189bd" />

---
<img width="1800" height="700" alt="Screenshot 2026-02-09 215805" src="https://github.com/user-attachments/assets/1c89786e-7923-4b94-afd5-66eec62d828b" />

---
<img width="1803" height="514" alt="Screenshot 2026-02-09 220209" src="https://github.com/user-attachments/assets/706ac93a-5f41-4a6a-8de0-43aa45a39661" />

---
<img width="1806" height="670" alt="Screenshot 2026-02-09 220257" src="https://github.com/user-attachments/assets/b7dfe705-c41d-4482-b24d-538a88a0328a" />

---
<img width="1802" height="714" alt="Screenshot 2026-02-09 220404" src="https://github.com/user-attachments/assets/280e66b5-d45d-48a4-988d-a1b8f8d40291" />

---
<img width="1805" height="546" alt="Screenshot 2026-02-09 220442" src="https://github.com/user-attachments/assets/318f4f3c-954a-43c0-a680-f94540de2655" />

---
<img width="1802" height="792" alt="Screenshot 2026-02-09 221019" src="https://github.com/user-attachments/assets/ccec98ae-6b8b-4879-a555-eb7f04b3e0d4" />

---
<img width="1807" height="744" alt="Screenshot 2026-02-09 221206" src="https://github.com/user-attachments/assets/71e7cb94-a68b-4c57-9e5b-f61acf505584" />

---
<img width="1800" height="781" alt="Screenshot 2026-02-09 221315" src="https://github.com/user-attachments/assets/5322461b-fa69-49fb-b1ef-c6e9708a56f3" />

---
<img width="1794" height="516" alt="Screenshot 2026-02-09 221405" src="https://github.com/user-attachments/assets/7f2283cb-d8e3-4643-8d00-69d4b2a98f75" />

---

## Author
SHEDRCK BUCAGU ELISA  
26939

## Date
February 7, 2026
