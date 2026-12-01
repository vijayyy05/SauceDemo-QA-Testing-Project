
# SauceDemo QA Testing Project

![API Tests](https://github.com/vijayyy05/SauceDemo-QA-Testing-Project/actions/workflows/api-tests.yml/badge.svg)

A complete Software Quality Assurance (QA) testing project covering Manual Testing, Bug Reporting, UI Automation Testing, API Testing, and Continuous Integration using GitHub Actions.

## Project Overview

This project demonstrates practical QA testing skills using the SauceDemo web application and ReqRes REST API.

## Project Modules

### Part 1 – Manual Testing
- Created a Test Plan.
- Designed and executed 30 test cases.
- Covered login, product listing, sorting, cart, and checkout.
- Documented test execution results.

### Part 2 – Bug Reporting
- Identified and documented 5 bugs.
- Created detailed bug reports with steps to reproduce.
- Included expected and actual results.
- Attached screenshots as evidence.
- Created GitHub Issues for reported bugs.

### Part 3 – UI Automation Testing

**Technologies:** Java 21, Selenium WebDriver, TestNG, Maven

Automated 9 UI test scenarios:
1. Valid Login
2. Invalid Login
3. Empty Login
4. Locked Out User Login
5. Products Page Display
6. Price Low to High Sorting
7. Price High to Low Sorting
8. Add Product to Cart
9. Verify Product in Cart

**Execution:** 
```bash
cd Part-3-Automation
mvn clean test
```

### Part 4 – API Testing

**Technologies:** Java 21, REST Assured, TestNG, Maven

API tested: https://reqres.in

Test scenarios:
1. GET – Retrieve users and validate response.
2. POST – Create a user and validate response.
3. POST – Validate missing password error.
4. GET – Validate user not found (404).

**Execution:**
```bash
cd Part-4-API-Testing
mvn clean test
```

## GitHub Actions – Continuous Integration

Configured GitHub Actions to automatically execute API tests on every push and pull request to the main branch.

- Operating System: Ubuntu
- Java Version: 21
- Build Tool: Maven
- Workflow: `.github/workflows/api-tests.yml`

**Latest API workflow:** Successful

[View GitHub Actions](https://github.com/vijayyy05/SauceDemo-QA-Testing-Project/actions)

## Project Structure

```text
SauceDemo-QA-Testing-Project/
│
├── .github/
│   └── workflows/
│       └── api-tests.yml
│
├── Bug-Reports/
│
├── Part-3-Automation/
│   ├── pom.xml
│   └── src/
│
├── Part-4-API-Testing/
│   ├── pom.xml
│   ├── README.md
│   └── src/
│
└── README.md
```

## Tools & Technologies

- Java 21
- Selenium WebDriver
- TestNG
- REST Assured
- Maven
- Git & GitHub
- GitHub Actions
- IntelliJ IDEA

## Author

**Vijay Vishwakarma**

GitHub: [@vijayyy05](https://github.com/vijayyy05)

---

This project was created for practical learning and demonstration of Software Testing and Quality Assurance concepts.
