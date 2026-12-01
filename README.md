# Selenium TestNG Automation Framework

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36)
![Allure](https://img.shields.io/badge/Reporting-Allure-purple)
![GitHub Actions](https://img.shields.io/badge/CI%2FCD-GitHub%20Actions-2088FF)
![License](https://img.shields.io/badge/License-MIT-blue)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

## 📖 Project Overview

An enterprise-style web UI automation framework developed from scratch using Java, Selenium WebDriver, TestNG, and Maven.

This project aims to deliver a scalable, reusable, maintainable, and reliable test automation solution by incorporating software engineering principles, automation design patterns, intelligent test data management, comprehensive reporting, and continuous integration.

The framework automates functional test scenarios for a practice e-commerce application, demonstrating practical SDET and test automation engineering skills.

## 🎯 Project Objectives

- Build a structured UI automation framework from scratch.
- Automate 26 published e-commerce test scenarios.
- Implement the Page Object Model design pattern.
- Apply object-oriented programming and SOLID principles.
- Develop reusable framework components.
- Support data-driven and cross-browser testing.
- Enable thread-safe parallel execution.
- Generate interactive Allure Reports.
- Integrate automated testing with GitHub Actions.
- Ensure test independence, reliability, and maintainability.

## 🌐 Application Under Test (AUT)

| Details | Information |
|---|---|
| Application | Automation Exercise |
| Domain | E-commerce |
| Application URL | [automationexercise.com](https://automationexercise.com/) |
| Official Test Cases | [View Test Cases](https://automationexercise.com/test_cases) |
| Testing Scope | Web UI Automation |
| Target Test Scenarios | 26 |

Automation Exercise is a practice e-commerce application designed for developing and improving software testing and automation skills.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 LTS | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution, assertions and lifecycle management |
| Apache Maven | Build and dependency management |
| Maven Surefire | Automated test execution |
| Allure Reports | Interactive test reporting and failure diagnostics |
| Log4j2 | Structured framework logging |
| Selenium Manager | Browser driver management |
| TestNG DataProvider | Data-driven testing |
| Java Properties | Configuration management |
| Git | Version control |
| GitHub Actions | Continuous integration |
| IntelliJ IDEA | Development environment |

## 🧪 Test Automation Coverage

| Test Case ID | Test Scenario | Status |
|---|---|---|
| TC01 | User registration | ⏳ Planned |
| TC02 | Successful login | ⏳ Planned |
| TC03 | Invalid login | ⏳ Planned |
| TC04 | User logout | ⏳ Planned |
| TC05 | Registration with an existing email | ⏳ Planned |
| TC06 | Contact form submission | ⏳ Planned |
| TC07 | Test cases page navigation | ⏳ Planned |
| TC08 | Product listing and product details | ⏳ Planned |
| TC09 | Product search | ⏳ Planned |
| TC10 | Homepage subscription | ⏳ Planned |
| TC11 | Cart page subscription | ⏳ Planned |
| TC12 | Add multiple products to cart | ⏳ Planned |
| TC13 | Cart quantity verification | ⏳ Planned |
| TC14 | Checkout with registration during checkout | ⏳ Planned |
| TC15 | Checkout with prior registration | ⏳ Planned |
| TC16 | Checkout with an existing account | ⏳ Planned |
| TC17 | Remove products from cart | ⏳ Planned |
| TC18 | Product category navigation | ⏳ Planned |
| TC19 | Product brand navigation | ⏳ Planned |
| TC20 | Search and cart persistence after login | ⏳ Planned |
| TC21 | Product review submission | ⏳ Planned |
| TC22 | Add recommended products to cart | ⏳ Planned |
| TC23 | Checkout address verification | ⏳ Planned |
| TC24 | Invoice download verification | ⏳ Planned |
| TC25 | Scroll navigation using arrow button | ⏳ Planned |
| TC26 | Scroll navigation without arrow button | ⏳ Planned |

### Automation Progress

| Metric | Count |
|---|---:|
| Total target scenarios | 26 |
| Automated | 0 |
| Pending | 26 |
| Automation coverage | 0% |

## 🔍 Testing Types

- Functional testing
- Positive testing
- Negative testing
- Smoke testing
- Regression testing
- End-to-end testing
- Cross-browser testing
- Data-driven testing

## ⚙️ Planned Framework Features

### Framework Design

- Page Object Model (POM)
- Reusable page components
- Centralized WebDriver factory
- Browser lifecycle management
- Environment and configuration management
- Reusable utility classes
- Test data models

### Selenium Automation

- Dynamic element handling
- Explicit wait management
- Browser actions
- JavaScript execution where necessary
- Alert handling
- File upload and download validation
- Cross-browser execution
- Headless browser execution

### TestNG Capabilities

- Test annotations and lifecycle management
- Test assertions
- Test groups
- DataProvider
- TestNG suite configuration
- TestNG listeners
- Parallel test execution
- ThreadLocal WebDriver management

### Reporting and Diagnostics

- Interactive Allure HTML reports
- Automatic screenshot attachments on failure
- Test execution steps
- Test severity and categorization
- Test execution timeline
- Historical execution trends
- Structured Log4j2 logging
- Failure analysis and stack traces

### Continuous Integration

- GitHub Actions workflows
- Automated Maven test execution
- Headless browser execution
- Allure report generation
- Test result and screenshot artifacts

## 🏗️ Proposed Framework Architecture

```text
           ┌──────────────────────────────┐
           │      TestNG Test Suites      │
           └──────────────┬───────────────┘
                          │
           ┌──────────────▼───────────────┐
           │         Test Classes         │
           └──────────────┬───────────────┘
                          │
           ┌──────────────▼───────────────┐
           │     Page Object Model        │
           └──────────────┬───────────────┘
                          │
           ┌──────────────▼───────────────┐
           │      Selenium WebDriver      │
           └──────────────┬───────────────┘
                          │
           ┌──────────────▼───────────────┐
           │     Automation Exercise      │
           └──────────────────────────────┘

    Supporting Framework Components
    ├── WebDriver Factory
    ├── Configuration Management
    ├── Test Data Management
    ├── Reusable Utilities
    ├── TestNG Listeners
    ├── Log4j2 Logging
    └── Allure Reporting
```

## 📂 Proposed Project Structure

```text
Selenium-TestNG-Automation-Framework/
│
├── .github/
│   └── workflows/
│       └── automation.yml
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/automationexercise/
│   │           ├── config/
│   │           ├── drivers/
│   │           ├── pages/
│   │           ├── components/
│   │           ├── models/
│   │           └── utils/
│   │
│   └── test/
│       ├── java/
│       │   └── com/automationexercise/
│       │       ├── base/
│       │       ├── listeners/
│       │       ├── dataproviders/
│       │       └── tests/
│       │           ├── authentication/
│       │           ├── products/
│       │           ├── cart/
│       │           ├── checkout/
│       │           ├── contact/
│       │           ├── subscription/
│       │           └── navigation/
│       │
│       └── resources/
│           ├── config/
│           │   └── config.properties
│           ├── testdata/
│           ├── suites/
│           │   ├── smoke.xml
│           │   └── regression.xml
│           ├── allure.properties
│           └── log4j2.xml
│
├── docs/
├── target/                  # Generated build and test artifacts
├── .gitignore
├── pom.xml
├── LICENSE
└── README.md
```

The project structure will evolve incrementally as new framework components are implemented.

## 📐 Design Principles

- Object-Oriented Programming (OOP)
- SOLID principles
- DRY — Don't Repeat Yourself
- KISS — Keep It Simple
- YAGNI — You Aren't Gonna Need It
- Separation of concerns
- Encapsulation and abstraction
- Single responsibility
- Composition over inheritance where appropriate
- Reusability and maintainability
- Independent test execution

## 🚀 Getting Started

### Prerequisites

- Java 21 LTS
- Apache Maven
- Git
- IntelliJ IDEA
- Google Chrome, Mozilla Firefox or Microsoft Edge
- Allure Commandline, for local report viewing

### Verify the Environment

```bash
java -version
mvn -version
git --version
```

### Planned Test Execution Commands

Execute the test suite:

```bash
mvn clean test
```

Execute smoke tests:

```bash
mvn clean test -Dgroups=smoke
```

Execute regression tests:

```bash
mvn clean test -Dgroups=regression
```

Execute tests using a specific browser:

```bash
mvn clean test -Dbrowser=chrome
```

Execute tests in headless mode:

```bash
mvn clean test -Dheadless=true
```

These commands will be supported after the corresponding framework components and Maven configurations are implemented.

## 📊 Allure Reporting

Allure Reports will be used as the primary test execution reporting solution.

### Reporting Capabilities

- Test execution summaries
- Passed, failed, broken and skipped test statistics
- Test execution duration
- Detailed test execution steps
- Failure screenshots
- Error messages and stack traces
- Feature and severity categorization
- Execution environment information
- Test execution timeline
- Historical execution trends with retained report history

### Planned Report Commands

Generate the Allure report:

```bash
mvn allure:report
```

Generate and open the Allure report:

```bash
mvn allure:serve
```

Alternatively, using the Allure command-line tool:

```bash
allure serve target/allure-results
```

These commands require Allure integration to be configured first.

## 📝 Logging Strategy

Log4j2 will be used for structured framework logging.

The logging strategy will capture:

- Test execution start and completion
- Browser initialization and termination
- Navigation events
- Important test actions
- Configuration information
- Warnings and exceptions
- Test failure diagnostics

Sensitive information will not be included in framework logs.

## 🔄 CI/CD Integration

GitHub Actions will automate the test execution lifecycle.

### Planned Pipeline

```text
Code Push / Pull Request
            │
            ▼
    Checkout Repository
            │
            ▼
      Configure Java
            │
            ▼
   Resolve Maven Dependencies
            │
            ▼
      Execute UI Tests
            │
            ▼
   Generate Allure Reports
            │
            ▼
    Upload Test Artifacts
```

### CI Artifacts

- Allure HTML reports
- Allure raw test results
- Test failure screenshots
- TestNG and Maven execution results
- Framework logs

## 🔒 Test Data and Security

- Use synthetic test data and dedicated test accounts.
- Generate unique email addresses for registration tests.
- Avoid hardcoded credentials.
- Use simulated payment information only.
- Store sensitive configuration outside version control.
- Use GitHub Secrets when required.
- Clean up accounts created during test execution.
- Ensure tests remain independent and repeatable.
- Exclude generated reports and build artifacts from version control.

## 🗺️ Development Roadmap

| Phase | Milestone | Status |
|---|---|---|
| 01 | GitHub repository and documentation | 🔄 In Progress |
| 02 | Java and Maven project setup | ⏳ Planned |
| 03 | TestNG fundamentals | ⏳ Planned |
| 04 | Selenium WebDriver fundamentals | ⏳ Planned |
| 05 | First end-to-end automated test | ⏳ Planned |
| 06 | Page Object Model implementation | ⏳ Planned |
| 07 | WebDriver factory and browser management | ⏳ Planned |
| 08 | Configuration management | ⏳ Planned |
| 09 | Synchronization and reusable utilities | ⏳ Planned |
| 10 | Data-driven testing and test data management | ⏳ Planned |
| 11 | Log4j2 logging and TestNG listeners | ⏳ Planned |
| 12 | Screenshot capture and Allure reporting | ⏳ Planned |
| 13 | Functional test coverage expansion | ⏳ Planned |
| 14 | Smoke and regression test suites | ⏳ Planned |
| 15 | Cross-browser and headless execution | ⏳ Planned |
| 16 | Parallel execution and ThreadLocal | ⏳ Planned |
| 17 | GitHub Actions CI/CD integration | ⏳ Planned |
| 18 | Allure report artifacts and historical trends | ⏳ Planned |
| 19 | Framework optimization and final documentation | ⏳ Planned |

## 📈 Success Criteria

- Automation coverage of all 26 target UI scenarios.
- Reliable and repeatable test execution.
- Independent and maintainable test cases.
- Reusable page objects and framework components.
- Configurable cross-browser execution.
- Thread-safe parallel testing.
- Comprehensive Allure Reports.
- Meaningful failure diagnostics.
- Automated CI execution.
- Clear framework documentation.

## 🚧 Project Status

**Under Active Development**

This framework is being developed incrementally, with each milestone focusing on a specific automation engineering concept and its practical implementation.

Planned features and execution commands will be updated as their implementation is completed and verified.

## 👨‍💻 Author

**Gaurav Bhardwaj**

SDET | Software Test Automation | Quality Engineering

## 📄 License

This project is licensed under the MIT License.

## 🙏 Acknowledgements

- [Automation Exercise](https://automationexercise.com/)
- [Selenium WebDriver](https://www.selenium.dev/)
- [TestNG](https://testng.org/)
- [Apache Maven](https://maven.apache.org/)
- [Allure Report](https://allurereport.org/)
- [Apache Log4j](https://logging.apache.org/log4j/2.x/)
- [GitHub Actions](https://github.com/features/actions)
