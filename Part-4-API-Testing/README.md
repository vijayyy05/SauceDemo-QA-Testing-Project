
# Part 4 – API Testing Automation

## 1. Project Overview

This project focuses on automated API testing of the ReqRes REST API using Java and Rest Assured.

The objective is to validate API functionality, verify HTTP response status codes, inspect JSON response structures, and test how the API handles invalid or missing request data.

The test suite contains four automated test scenarios covering successful GET and POST requests, negative testing, and resource-not-found handling.

All test cases are executed using TestNG and managed through Maven.

---

## 2. Application Under Test

**API Name:** ReqRes

**Base URL:** https://reqres.in

**API Documentation:** https://reqres.in

ReqRes is a REST API service used for practicing and demonstrating API requests and responses.

The project uses the following endpoints:

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/users?page=2` | Retrieve a list of users |
| POST | `/api/users` | Create a new user |
| POST | `/api/register` | Test registration with missing password |
| GET | `/api/users/23` | Verify a non-existent user |

---

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Rest Assured 5.5.0 | Sending HTTP requests and validating API responses |
| TestNG 7.11.0 | Test execution and assertions |
| Maven | Dependency management and test execution |
| IntelliJ IDEA | Development environment |

---

## 4. Project Structure

```text
Part-4-API-Testing/
│
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── vijay/
│                   └── tests/
│                       └── ReqResApiTest.java
│
├── pom.xml
└── README.md
```

---

## 5. API Test Scenarios

### TC_API_001 – Verify GET Users API

**Objective:** Verify that the API successfully retrieves a list of users.

**Request Details:**
- Method: GET
- Endpoint: `/api/users?page=2`
- Expected Status Code: 200 OK

**Validations Performed:**
- Verify HTTP status code is 200.
- Verify the response contains the `page` field.
- Verify the `data` field exists and contains user records.
- Verify each user record contains:
    - `id`
    - `email`
    - `first_name`
    - `last_name`
    - `avatar`

**Expected Result:** API should return a successful response containing a list of users with the expected JSON fields.

**Actual Result:** Received status code 200 and successfully validated the user data structure.

**Status:** PASS

---

### TC_API_002 – Verify POST Create User API

**Objective:** Verify that a new user can be created by sending valid JSON data.

**Request Details:**
- Method: POST
- Endpoint: `/api/users`
- Expected Status Code: 201 Created

**Request Body:**

```json
{
  "name": "Vijay",
  "job": "QA Tester"
}
```

**Validations Performed:**
- Verify HTTP status code is 201.
- Verify the returned `name` matches the request.
- Verify the returned `job` matches the request.
- Verify the response contains a generated `id`.
- Verify the response contains `createdAt`.

**Expected Result:** API should return a successful creation response containing the submitted data and generated fields.

**Actual Result:** Received status code 201 with the expected name, job, ID, and creation timestamp.

**Status:** PASS

---

### TC_API_003 – Verify Registration with Missing Password

**Objective:** Verify that the API correctly handles a registration request with missing mandatory data.

**Request Details:**
- Method: POST
- Endpoint: `/api/register`
- Expected Status Code: 400 Bad Request

**Request Body:**

```json
{
  "email": "test@example.com"
}
```

**Validations Performed:**
- Verify HTTP status code is 400.
- Verify the response contains an `error` field.
- Verify the error message is not null.

**Expected Result:** API should reject the incomplete request and return an appropriate validation error.

**Actual Result:** Received status code 400 with the error message `Missing password`.

**Status:** PASS

---

### TC_API_004 – Verify User Not Found Response

**Objective:** Verify the API response when requesting a user ID that does not exist.

**Request Details:**
- Method: GET
- Endpoint: `/api/users/23`
- Expected Status Code: 404 Not Found

**Validations Performed:**
- Verify HTTP status code is 404.
- Verify the response body is a valid empty JSON object.
- Verify the returned JSON object contains no user data.

**Expected Result:** API should return a 404 response with an empty JSON object.

**Actual Result:** Received status code 404 with an empty JSON object.

**Status:** PASS

---

## 6. Test Execution

### Prerequisites

Make sure the following are installed:

- Java JDK 21
- Apache Maven
- IntelliJ IDEA or another Java IDE
- Internet connection

### Run the Automated Test Suite

Open the terminal inside the project directory and execute:

```bash
mvn clean test
```

Maven will:
1. Clean the previous build output.
2. Compile the test source code.
3. Execute the TestNG test suite through Maven Surefire.
4. Display the execution results.

---

## 7. Test Execution Summary

The following results were observed during the actual test execution:

| Metric | Result |
|---|---:|
| Total Test Cases | 4 |
| Passed | 4 |
| Failed | 0 |
| Skipped | 0 |

**Overall Execution Status: BUILD SUCCESS**

All four automated API test cases passed successfully.

---

## 8. Assertions and Validation Strategy

The test suite validates more than just HTTP status codes.

The following checks are implemented:

- HTTP status code assertions.
- JSON response field existence checks.
- User list and response structure validation.
- Request and response data comparison.
- Generated ID and timestamp validation.
- Error response validation.
- Empty JSON object validation for the not-found scenario.

This approach helps identify issues in both API behavior and response data.

---

## 9. Important Observation

ReqRes uses simulated demo endpoints for certain write operations.

During testing, the POST `/api/users` endpoint returned a generated user ID and creation timestamp. However, the demo endpoint does not permanently save the newly created user.

The test validates the returned creation response rather than expecting the new user to be stored.

The shared demo environment also has usage limits.

---

## 10. Future Improvements

The test suite can be extended with:

- More positive and negative API test cases.
- Response time validation.
- Schema validation using JSON Schema.
- Data-driven testing.
- Reusable request specifications.
- Environment-based configuration.
- Automated execution using GitHub Actions.
- HTML test execution reports.

---

## 11. Author

**Vijay Vishwakarma**

GitHub: https://github.com/vijayyy05

**Repository:** SauceDemo QA Testing Project
