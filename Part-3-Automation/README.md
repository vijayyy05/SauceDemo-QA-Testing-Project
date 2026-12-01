# SauceDemo – QA Automation Testing Project

**A Selenium WebDriver Automation Testing Project using Java, TestNG and Maven**

---

## 1. Project Overview

This project is an automated software testing project developed to test the core functionalities of the SauceDemo e-commerce web application.

The project uses Selenium WebDriver with Java to automate real browser interactions and TestNG to organize, execute and validate test scenarios.

The primary objective of this project is to demonstrate practical knowledge of automation testing concepts, including:

- Automating web application test scenarios.
- Validating application behavior against expected results.
- Handling positive and negative test scenarios.
- Verifying product sorting functionality.
- Testing shopping cart operations.
- Using assertions to validate actual application results.
- Executing automated tests through Maven.

The automation scripts interact with the application through a real browser and verify whether the application behaves as expected.

## 2. Application Under Test

| Detail | Information |
|---|---|
| Application Name | SauceDemo |
| Application URL | https://www.saucedemo.com/ |
| Application Type | E-commerce Web Application |
| Browser Used | Brave Browser |
| Test Account | standard_user |
| Testing Type | Functional Automation Testing |

**Test Environment:**

The test scenarios are executed on the SauceDemo web application using the `standard_user` account. The automation scripts interact with the login page, products page and shopping cart.

## 3. Technology Stack

The following technologies and tools are used in this project:

| Technology / Tool | Version | Purpose |
|---|---|---|
| Java | JDK 21 | Writing automation scripts |
| Selenium WebDriver | 4.27.0 | Automating browser interactions |
| TestNG | 7.11.0 | Test organization, execution and assertions |
| Apache Maven | 3.9.11 | Dependency management and test execution |
| IntelliJ IDEA | 2025.1.3 | Development environment |
| Brave Browser | 158.0.8127.92 | Browser used for testing |
| ChromeDriver | 158.0.8127.88 | Browser automation driver |

### Why These Technologies?

- **Java:** Used to write reusable and structured automation test scripts.
- **Selenium WebDriver:** Used to locate web elements, enter data, click buttons and interact with the browser.
- **TestNG:** Used to define test methods, set execution priorities and validate results using assertions.
- **Maven:** Used to manage project dependencies and execute the test suite through a single command.
- **IntelliJ IDEA:** Used to develop, manage and debug the automation project.

## 4. Project Structure

The project follows a standard Maven directory structure.

```text
SauceDemo-Automation
│
├── pom.xml
│
├── README.md
│
└── src
    └── test
        └── java
            └── com
                └── vijay
                    └── tests
                        └── LoginTest.java
```

### Folder and File Description

| File / Folder | Description |
|---|---|
| `pom.xml` | Contains project configuration, dependencies and Maven build settings. |
| `README.md` | Provides project documentation and execution instructions. |
| `src/test/java` | Stores the automation test source files. |
| `com.vijay.tests` | Package containing the test classes. |
| `LoginTest.java` | Contains the Selenium automation scripts for all nine test scenarios. |

## 5. Automated Test Scenarios

A total of **9 functional test scenarios** have been automated.

The scenarios cover login validation, product page verification, product sorting and shopping cart functionality.

| Test ID | Test Scenario | Validation / Expected Result |
|---|---|---|
| TC01 | Valid Login | User should successfully log in using valid credentials. |
| TC02 | Invalid Login | Appropriate error message should appear for incorrect credentials. |
| TC03 | Empty Login | Username required validation message should appear. |
| TC04 | Locked Out User Login | Locked-out user should not be allowed to log in. |
| TC05 | Products Page Display | Products heading and product list should be visible after login. |
| TC06 | Product Sorting – Low to High | Products should be sorted by ascending price. |
| TC07 | Product Sorting – High to Low | Products should be sorted by descending price. |
| TC08 | Add Product to Cart | Cart badge should display 1 after adding a product. |
| TC09 | Verify Product in Cart | Sauce Labs Backpack should be displayed on the cart page. |

### Test Coverage Details

**Login Functionality**
- Successful login using valid credentials.
- Validation of incorrect credentials.
- Validation when login fields are empty.
- Verification of locked-out user restrictions.

**Products Page**
- Verification of the products page after successful login.
- Verification of product sorting from low to high.
- Verification of product sorting from high to low.

**Shopping Cart**
- Verification that a product can be added to the cart.
- Verification that the selected product appears inside the cart.

## 6. Automation Implementation

The automation scripts are implemented using Selenium WebDriver and TestNG.

### Browser Initialization

A common browser setup method is created to initialize the Brave browser using ChromeDriver.

This avoids repeating browser configuration code in every test method.

### Web Element Identification

Selenium locators are used to identify application elements.

Examples used in this project:

- `By.id()`
- `By.className()`
- `By.cssSelector()`

### Browser Interactions

The automation scripts perform actions such as:

- Opening the application URL.
- Entering login credentials.
- Clicking the login button.
- Selecting product sorting options.
- Adding products to the shopping cart.
- Opening the shopping cart.
- Reading product information from the page.

### Assertions and Validation

TestNG assertions are used to compare actual application behavior with expected results.

Examples:

- `Assert.assertEquals()` – Verifies whether two values are equal.
- `Assert.assertTrue()` – Verifies whether a condition is true.

If an assertion fails, TestNG marks the test as failed.

### Test Execution Priority

TestNG priority is used to maintain the intended execution sequence of the nine test methods.

### Browser Execution Delays

Two-second pauses are added after important browser actions to make the automated execution easier to observe during learning and demonstration.

## 7. Prerequisites

Before executing this project, ensure the following software is installed:

1. Java JDK 21
2. Apache Maven
3. IntelliJ IDEA
4. Brave Browser
5. Compatible ChromeDriver

Verify the Java and Maven installations using:

```bash
java -version
mvn -version
```

### Browser Driver Configuration

The project uses Brave Browser with ChromeDriver.

The browser executable and driver paths are configured in `LoginTest.java`.

Update these paths according to your local installation if required.

## 8. How to Run the Project

Follow these steps to execute the automation test suite.

### Step 1: Clone the Repository

```bash
git clone https://github.com/vijayyy05/SauceDemo-QA-Testing-Project.git
```

### Step 2: Open the Automation Project

Open the `SauceDemo-Automation` folder in IntelliJ IDEA.

### Step 3: Verify Project Configuration

- Ensure Java JDK 21 is configured.
- Ensure Maven dependencies are downloaded.
- Verify the Brave Browser installation path.
- Verify the ChromeDriver executable path.

### Step 4: Execute the Test Suite

Open the terminal in the project root directory and run:

```bash
mvn clean test
```

Maven will clean the previous build output, compile the test source files and execute the TestNG test suite through the Maven Surefire plugin.

### Step 5: Verify Execution Results

After execution, check the terminal output for the test summary and build status.

A successful execution should display:

```text
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

## 9. Test Execution Results

The following results were obtained during the latest successful Maven execution.

| Execution Metric | Result |
|---|---:|
| Total Test Cases | 9 |
| Passed | 9 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build Status | BUILD SUCCESS |
| Total Execution Time | Approximately 1 minute 46 seconds |

**Execution Summary:**

All nine automated test scenarios executed successfully.

No test failures, execution errors or skipped tests were reported in the latest Maven run.

## 10. Reports and Test Results

Maven Surefire generates test execution reports after running the test suite.

The reports are generally available inside:

```text
target
└── surefire-reports
```

These reports contain information about executed tests, their results and execution details.

## 11. Learning Outcomes

Through this project, the following practical concepts were implemented:

- Understanding Selenium WebDriver architecture and browser automation.
- Writing Java-based automation scripts.
- Identifying web elements using Selenium locators.
- Automating login and shopping cart workflows.
- Performing positive and negative testing.
- Validating application behavior using TestNG assertions.
- Managing test execution order using TestNG priorities.
- Managing dependencies using Maven.
- Executing automation tests through command-line instructions.
- Understanding automated test execution reports.

## 12. Future Enhancements

The project can be extended with additional automation capabilities:

- Implement Page Object Model (POM).
- Add data-driven testing using TestNG DataProviders.
- Add explicit waits using WebDriverWait.
- Generate detailed HTML test reports.
- Integrate the project with Jenkins for CI/CD execution.
- Add cross-browser testing.
- Expand test coverage for checkout and order completion workflows.

## 13. Author

**Vijay Vishwakarma**

GitHub: https://github.com/vijayyy05

---

**Project:** SauceDemo QA Automation Testing  
**Framework:** Selenium WebDriver + Java + TestNG + Maven  
**Testing Focus:** Functional Web Application Automation
