# GoRest API Automation – CRUD Framework

This project is a REST API automation framework built using Java, Rest Assured, TestNG, and Maven.
It performs complete CRUD (Create, Read, Update, Delete) operations on the GoRest public API.

This framework is designed for:
- Learning real-world API automation
- Interview preparation
- Clean and scalable framework design
- Hands-on practice with Rest Assured + TestNG

---

## Tech Stack

- Java 11
- Maven
- Rest Assured
- TestNG
- Jackson
- SLF4J
- GoRest Public API

---

## Project Structure

gorest-api-automation
│
├── pom.xml
│
└── src
    └── test
        ├── java
        │   └── com
        │       └── company
        │           └── gorest
        │               ├── base
        │               │   └── BaseTest.java
        │               │
        │               ├── client
        │               │   └── UserApiClient.java
        │               │
        │               ├── models
        │               │   └── User.java
        │               │
        │               ├── tests
        │               │   └── UserCrudTest.java
        │               │
        │               └── utils
        │                   ├── ConfigReader.java
        │                   └── TestDataUtil.java
        │
        └── resources
            └── testng.xml (optional)

---

## Prerequisites

Before running the project, ensure you have:

- Java 11 installed
- Maven installed
- GoRest API access token

---

## Getting GoRest Token

1. Go to https://gorest.co.in
2. Sign up or log in
3. Generate a Personal Access Token
4. Copy the token

---

## Configuration

Open the file:

src/test/java/com/company/gorest/utils/ConfigReader.java

Update the token value:

public static final String TOKEN = "Bearer YOUR_GOREST_API_TOKEN";

Replace YOUR_GOREST_API_TOKEN with your actual token.
The word "Bearer" is mandatory.

---

## What This Framework Tests

The framework validates complete CRUD functionality for User API.

Test flow:

1. Create User (POST)
2. Get User (GET)
3. Update User (PUT)
4. Delete User (DELETE)
5. Verify Deleted User (GET – 404)
6. Negative test for invalid user ID

---

## How to Run Tests

Navigate to the project root directory and run:

mvn clean test

---

## Sample Execution Output

T E S T S
Running TestSuite

CREATE USER → Status Code: 201
User created successfully

GET USER → Status Code: 200
User details verified

UPDATE USER → Status Code: 200
User updated successfully

DELETE USER → Status Code: 204
User deleted successfully

VERIFY DELETE → Status Code: 404
User not found as expected

Tests run: 5, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS

---

## Framework Design Explanation

- BaseTest
  Handles base URI, authorization, and request specification

- UserApiClient
  Contains all API request methods (POST, GET, PUT, DELETE)

- User POJO
  Used for request and response body mapping

- TestDataUtil
  Generates dynamic test data

- TestNG
  Controls test execution and priority

---


