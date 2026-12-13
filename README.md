# OrangeHRM UI Automation Framework

## Overview

This project is a UI Test Automation Framework built using **Java, Selenium WebDriver, and TestNG** to automate key functionalities of the OrangeHRM web application.

The framework follows the **Page Object Model (POM)** design pattern to improve code organization, maintainability, and reusability.

It also supports parallel test execution across multiple browsers and generates detailed test execution reports using Allure.

## Technologies & Tools

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Reporting:** Allure Reports
- **Logging:** Log4j2
- **Test Retry Mechanism:** TestNG IRetryAnalyzer
- **Browsers:** Chrome, Firefox, Microsoft Edge
- **Version Control:** Git & GitHub

## Key Features

- Page Object Model (POM) implementation.
- Reusable BasePage and common UI interaction methods.
- WebDriver management using DriverFactory.
- Configuration management through ConfigReader.
- Explicit waits for reliable element interactions.
- Cross-browser testing.
- Parallel test execution using TestNG.
- Automatic retry mechanism for failed test attempts.
- Allure reporting for test execution results.
- Logging support for execution tracking.

## Test Scenarios

The project covers key OrangeHRM functionalities, including:

### 1. Login
- Valid login.
- Login functionality validation.

### 2. Employee Management
- Navigate to the PIM module.
- Open the Add Employee form.
- Enter employee details.
- Save employee information.
- Validate successful navigation to the Personal Details page.

### 3. Admin User Management
- Navigate to the Admin module.
- Open the Add User form.

## Project Structure

```text
OrangeHRM
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── config
│   │   │   │   └── ConfigReader.java
│   │   │   ├── driver
│   │   │   │   └── DriverFactory.java
│   │   │   └── pages
│   │   │       ├── BasePage.java
│   │   │       ├── LoginPage.java
│   │   │       ├── DashboardPage.java
│   │   │       ├── PimPage.java
│   │   │       ├── AddEmployeePage.java
│   │   │       └── AdminUserPage.java
│   │   │
│   └── test
│       ├── java
│       │   ├── base
│       │   │   └── BaseTest.java
│       │   ├── tests
│       │   │   ├── LoginTests.java
│       │   │   ├── EmployeeTests.java
│       │   │   └── AdminUserTests.java
│       │   └── listeners
│       │       ├── RetryAnalyzer.java
│       │       └── RetryTransFormer.java
│       │
│       └── resources
│           ├── testng.xml
│           └── allure.properties
│
├── pom.xml
└── README.md
```

## Prerequisites

Make sure the following tools are installed:

- Java JDK 26 or a compatible configured JDK.
- Apache Maven.
- Allure Commandline.
- Google Chrome, Mozilla Firefox, and Microsoft Edge.

## Configuration

Before running the tests, configure the application settings in your project configuration file.

Make sure the following properties are correctly configured:

- `base.url`
- `browser`
- `explicit.wait`

Update the browser and application URL according to your environment.

## How to Run the Tests

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project directory:

```bash
cd OrangeHRM
```

Run the test suite:

```bash
mvn clean test
```

The Maven Surefire Plugin executes the TestNG suite configured in the project.

## Allure Reports

After test execution, generate the Allure report:

```bash
allure generate target/allure-results --clean -o allure-report
```

Open the report:

```bash
allure open allure-report
```

The report provides an overview of test results, execution details, and failure information.

## Parallel Execution

The framework uses TestNG parallel execution to run tests across multiple browsers:

- Chrome
- Firefox
- Microsoft Edge

Parallel execution is configured through the TestNG XML suite.

## Author

**Roqaya Elebedy Rezk Salim**

Software Testing Engineer


