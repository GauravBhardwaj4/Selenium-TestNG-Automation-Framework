# Selenium TestNG Automation Framework

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.52.0-43B02A)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-red)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![Cross-browser Tests](https://img.shields.io/badge/Cross--browser_Tests-15%2F15_Passed-brightgreen)
![Status](https://img.shields.io/badge/Status-In_Development-yellow)

## 📖 Project Overview

An enterprise-style web UI automation framework developed from scratch using Java, Selenium WebDriver, TestNG and Maven. The project demonstrates practical SDET skills through reusable framework components, object-oriented programming, data-driven testing and browser-independent test scripts.

The framework currently automates authentication scenarios for SauceDemo and is being developed incrementally toward configurable cross-browser execution, comprehensive reporting and continuous integration.

## 🎯 Project Objectives

- Build a maintainable and reusable UI automation framework.
- Implement Page Object Model (POM) using Selenium PageFactory.
- Apply OOP, separation of concerns and appropriate design patterns.
- Centralize browser creation and lifecycle management.
- Support positive, negative and data-driven testing.
- Expand coverage to inventory, cart and checkout workflows.
- Introduce configuration management, reporting and CI/CD.

## 🌐 Application Under Test

| Details | Information |
|---|---|
| Application | SauceDemo (Swag Labs) |
| Domain | E-commerce |
| URL | [saucedemo.com](https://www.saucedemo.com/) |
| Testing scope | Web UI automation |
| Current coverage | Homepage and authentication |
| Planned coverage | Inventory, cart and checkout |

## 🛠️ Technology Stack

| Technology | Purpose | Status |
|---|---|---|
| Java 21 | Programming language | Implemented |
| Selenium WebDriver 4.52.0 | Browser automation | Implemented |
| TestNG 7.12.0 | Execution, assertions and lifecycle | Implemented |
| Apache Maven | Dependency and build management | Implemented |
| Selenium PageFactory | Page object initialization | Implemented |
| TestNG DataProvider | Parameterized testing | Implemented |
| Selenium Manager | Browser driver management | Used by Selenium |
| Git and GitHub | Version control | In use |
| IntelliJ IDEA | Development environment | In use |
| Java Properties | Configuration management | In progress |
| Allure Reports | Test reporting | Planned |
| Log4j2 | Structured logging | Planned |
| GitHub Actions | Continuous integration | Planned |

## ✨ Implemented Framework Features

- Page Object Model with private WebElements and `@FindBy` locators.
- PageFactory initialization and reusable login methods.
- Positive and negative authentication tests with exact error-message assertions.
- External TestNG DataProvider using `Object[][]`.
- Reusable BaseTest with inherited `@BeforeMethod` and `@AfterMethod` lifecycle methods.
- Centralized DriverFactory supporting Chrome, Firefox and Edge initialization.
- Static factory method returning the WebDriver interface.
- IllegalArgumentException for unsupported browser names.
- Browser maximization, implicit wait configuration and session cleanup.
- Independent browser initialization for each test invocation during sequential execution.

## 🧪 Test Automation Coverage

| ID | Scenario | Chrome | Firefox | Edge |
|---|---|---|---|---|
| TC01 | Verify homepage title | Passed | Passed | Passed |
| TC02 | Login with valid credentials | Passed | Passed | Passed |
| TC03 | Login with invalid password | Passed | Passed | Passed |
| TC04 | Login with invalid username | Passed | Passed | Passed |
| TC05 | Login with locked-out user | Passed | Passed | Passed |

### Verified Cross-Browser Executions

**Execution dates:** 12–14 December 2026  
**Browsers:** Chrome, Firefox and Edge (separate sequential runs)  
**Runner:** IntelliJ IDEA / TestNG; `testng.xml` verified on Firefox and Edge

| Metric | Result |
|---|---:|
| Total test invocations | 15 |
| Passed | 15 |
| Failed | 0 |
| Skipped | 0 |
| Pass rate | 100% |
| Process exit code | 0 |

```text
Chrome Browser Selected
Expected Title : Swag Labs
Actual Title : Swag Labs

===============================================
Default Suite
Total tests run: 5, Passes: 5, Failures: 0, Skips: 0
===============================================
```

Excerpt from the successful Chrome run. Five unique scenarios (one homepage test and four data-driven login scenarios) passed separately on each of three browsers. The aggregate 15/15 pass rate describes these local runs, not total application coverage.

### Browser Compatibility

| Browser | Driver implementation | Execution status |
|---|---|---|
| Chrome | ChromeDriver | Verified: 5/5 passed |
| Firefox | FirefoxDriver | Verified: 5/5 passed |
| Edge | EdgeDriver | Verified: 5/5 passed |

## 🏗️ Framework Architecture

```mermaid
flowchart TD
    A[TestNG] --> B[LoginpageTest]
    B -->|Inherits| C[BaseTest]
    B -->|Uses| D[LoginPage]
    B -->|Consumes| E[LoginTestData]
    C -->|Creates driver through| F[DriverFactory]
    F --> G[ChromeDriver]
    F --> H[FirefoxDriver]
    F --> I[EdgeDriver]
    D --> J[Selenium WebDriver]
    G --> J
    H --> J
    I --> J
    J --> K[SauceDemo]
```

| Component | Responsibility |
|---|---|
| DriverFactory | Selects, initializes and returns the requested browser driver |
| BaseTest | Manages browser setup, configuration and cleanup |
| LoginPage | Encapsulates page locators and browser interactions |
| LoginTestData | Supplies login credentials and expected results |
| LoginpageTest | Executes scenarios and validates actual results |
| ConfigReader | Configuration reader scaffold; loading and integration pending |

## 📂 Current Project Structure

```text
Selenium-TestNG-Automation-Framework/
├── src/
│   ├── main/java/com/saucedemo/
│   │   ├── config/
│   │   │   └── ConfigReader.java
│   │   ├── driver/
│   │   │   └── DriverFactory.java
│   │   └── pages/
│   │       └── LoginPage.java
│   ├── main/resources/
│   │   └── config.properties
│   └── test/java/com/saucedemo/
│       ├── base/
│       │   └── BaseTest.java
│       ├── testdata/
│       │   └── LoginTestData.java
│       └── tests/
│           └── LoginpageTest.java
├── .gitignore
├── pom.xml
├── testng.xml
└── README.md
```

The tree shows core files on the `feature` branch, including configuration scaffolding; it is not an exhaustive listing.

## 📐 Design Principles and Java Concepts

| Concept | Practical implementation |
|---|---|
| Encapsulation | Private page elements accessed through public page methods |
| Inheritance | LoginpageTest extends BaseTest |
| Abstraction | Page methods hide Selenium interaction details |
| Polymorphism | WebDriver references support different browser implementations |
| Simple factory pattern | DriverFactory centralizes browser creation |
| DRY | Shared setup and teardown remove duplicate browser code |
| Separation of concerns | Separate page, test, data and driver responsibilities |
| Exception handling | Unsupported browser arguments fail explicitly |

### Browser Lifecycle

For each sequential test invocation, TestNG calls the inherited setup method, which obtains a driver from DriverFactory. The test uses that driver, and the inherited teardown method quits the browser session.

```java
// BaseTest.java
protected WebDriver driver;

@BeforeMethod
public void setUp() {
    driver = DriverFactory.createDriver("edge");
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}

@AfterMethod
public void tearDown() {
    if (driver != null) {
        driver.quit();
    }
}
```

### Data-Driven Testing

LoginTestData provides username, password, expected success status and expected error message for each login scenario. The test consumes the external provider:

```java
@Test(dataProvider = "loginData", dataProviderClass = LoginTestData.class)
public void verifyLogin(String username, String password,
                        boolean expectedResult, String expectedError) {
    // Execute login and validate the expected outcome.
}
```

## 🚀 Getting Started

### Prerequisites

- Java JDK 21
- Apache Maven
- Git
- IntelliJ IDEA or another Java IDE
- Chrome, Firefox or Microsoft Edge for the selected browser execution

### Clone the Repository

```bash
git clone https://github.com/GauravBhardwaj4/Selenium-TestNG-Automation-Framework.git
cd Selenium-TestNG-Automation-Framework
```

### Verify Environment

```bash
java -version
mvn -version
git --version
```

### Run Tests

The currently verified execution method is to import the Maven project into IntelliJ IDEA, allow dependencies to resolve, then right-click `testng.xml` and select **Run** (verified on Firefox and Edge). Running `LoginpageTest.java` directly is also a previously verified execution path.

The standard Maven test command is:

```bash
mvn clean test
```

Maven command-line execution should be verified against the project's Surefire configuration; the latest recorded successful run used IntelliJ TestNG.

### Select a Browser

Currently, browser selection is controlled in `BaseTest.java`:

```java
driver = DriverFactory.createDriver("edge");
```

To validate another installed browser, set the argument to `"chrome"`, `"firefox"` or `"edge"` and rerun the suite. No changes to the test methods are required. The feature branch currently selects Edge; external configuration is not wired in yet.

Unsupported browser names throw `IllegalArgumentException`. The current factory expects lowercase browser names.

### Configuration Management — In Progress

`ConfigReader.java` declares a shared `Properties` object and a static initialization block. `src/main/resources/config.properties` exists but needs its contents corrected to key-value pairs. Intended configuration:

```properties
browser=chrome
base.url=https://www.saucedemo.com/
implicit.wait=10
```

Remaining work: locate the classpath resource, load properties with resource closure and error handling, expose configuration accessors, integrate with BaseTest and test navigation, and verify execution. The example is intended configuration, not an operational feature yet.

### Planned Execution Options

The following commands are roadmap examples, not verified capabilities yet:

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
mvn clean test -Dgroups=smoke
mvn clean test -Dgroups=regression
```

## 🔍 Known Limitations

- Chrome CDP compatibility warning: Selenium reports CDP 158 and uses the nearest supported version, 156. All five tests passed despite this warning.
- Edge CDP compatibility warning: browser CDP 159 falls back to supported version 156. All five Edge tests passed. Address exact CDP compatibility before relying on CDP-specific functionality.
- Browser selection, application URL and implicit wait are currently hardcoded; external configuration is in progress.
- Implicit waits are used; explicit synchronization is planned.
- Parallel execution and ThreadLocal driver management are not implemented.
- Reporting, structured logging and CI/CD are planned, not operational.

## 📊 Reporting and Diagnostics — Planned

Allure is the planned reporting solution. Future integration will provide test summaries, execution duration, failure screenshots, stack traces, categorization and historical trends. Log4j2 is planned for structured logging, and TestNG listeners will support failure diagnostics.

Once Allure integration is configured, intended commands include:

```bash
mvn allure:report
mvn allure:serve
```

## 🔄 CI/CD Integration — Planned

GitHub Actions will eventually automate the following workflow:

```text
Push / Pull Request
        ↓
Checkout repository
        ↓
Configure Java and Maven
        ↓
Execute headless UI tests
        ↓
Generate reports
        ↓
Upload test artifacts
```

## 🔒 Test Data and Security

- Use dedicated public demo accounts and synthetic test data.
- Current SauceDemo credentials are publicly supplied practice credentials, not production secrets.
- Do not commit real passwords, tokens or sensitive configuration.
- Use environment variables or GitHub Secrets for sensitive values when needed.
- Exclude generated build artifacts, IDE files and reports from version control.
- Avoid logging sensitive credentials in production-oriented frameworks.

## 🗺️ Development Roadmap

| Phase | Milestone | Status |
|---|---|---|
| 01 | Repository, Java and Maven setup | Completed |
| 02 | Selenium and TestNG fundamentals | Completed |
| 03 | Page Object Model and PageFactory | Completed |
| 04 | Positive and negative login tests | Completed |
| 05 | External DataProvider | Completed |
| 06 | BaseTest and inheritance | Completed |
| 07 | DriverFactory and exception handling | Implemented |
| 08 | Chrome execution | Verified |
| 09 | Firefox and Edge execution | Verified |
| 10 | Configuration management | In progress |
| 11 | Explicit waits and reusable utilities | Planned |
| 12 | Inventory and product automation | Planned |
| 13 | Cart and checkout automation | Planned |
| 14 | Smoke and regression groups | Planned |
| 15 | Screenshots and TestNG listeners | Planned |
| 16 | Allure reporting and structured logging | Planned |
| 17 | Headless and thread-safe parallel execution | Planned |
| 18 | GitHub Actions CI/CD | Planned |
| 19 | Framework optimization and documentation | Planned |

## 📈 Success Criteria

- Reliable, repeatable and independent test execution.
- Reusable page objects and centralized browser management.
- Verified cross-browser execution with external configuration.
- Meaningful authentication, inventory, cart and checkout coverage.
- Thread-safe parallel execution and actionable failure diagnostics.
- Automated CI execution and comprehensive reports.
- Documentation that accurately reflects implemented and verified capabilities.

## 🚧 Project Status

**Under Active Development** — The homepage and authentication suite has passed all five scenarios on Chrome, Firefox and Edge (15 successful local invocations). Configuration management is the current milestone; reporting, parallel execution and CI/CD remain planned.

## 👨‍💻 Author

**Gaurav Bhardwaj**  
Software Test Automation | SDET | Quality Engineering

[GitHub](https://github.com/GauravBhardwaj4) · [LinkedIn](https://www.linkedin.com/in/gauravbhardwaj4/)

## 📄 License

MIT License, as stated in the original project documentation. See the repository's LICENSE file if present.

## 🙏 Acknowledgements

- [SauceDemo](https://www.saucedemo.com/)
- [Selenium WebDriver](https://www.selenium.dev/)
- [TestNG](https://testng.org/)
- [Apache Maven](https://maven.apache.org/)
- [Allure Report](https://allurereport.org/)
- [Apache Log4j](https://logging.apache.org/log4j/2.x/)
- [GitHub Actions](https://github.com/features/actions)
