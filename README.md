# Selenium TestNG Automation Framework

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.52.0-43B02A)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-red)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![Chrome Tests](https://img.shields.io/badge/Chrome_Tests-5%2F5_Passed-brightgreen)
![Status](https://img.shields.io/badge/Status-Active_Development-yellow)

## 📖 Project Overview

A modular web UI automation framework built with Java 21, Selenium WebDriver, TestNG, and Maven using the Page Object Model (POM) pattern. It currently automates SauceDemo authentication and homepage checks with externalized configuration, `ThreadLocal` WebDriver lifecycle management, explicit waits, and failure screenshot support.

## 🎯 Project Objectives

- Maintain a reusable, maintainable UI automation architecture.
- Implement Page Object Model (POM) with Selenium `PageFactory` and explicit waits.
- Centralize browser creation, configuration, and `ThreadLocal` session cleanup.
- Support positive, negative, and data-driven TestNG execution.
- Expand coverage to inventory, cart, and checkout workflows.
- Add reporting listeners and GitHub Actions CI/CD in the next phase.

## 🌐 Application Under Test

| Details | Information |
|---|---|
| Application | SauceDemo (Swag Labs) |
| Domain | E-commerce |
| URL | [saucedemo.com](https://www.saucedemo.com/) |
| Testing scope | Web UI automation |
| Current coverage | Homepage and authentication |
| Planned coverage | Inventory, cart, and checkout |

## 🛠️ Technology Stack

| Technology | Purpose | Status |
|---|---|---|
| Java 21 | Programming language | Implemented |
| Selenium WebDriver 4.52.0 | Browser automation | Implemented |
| TestNG 7.12.0 | Execution, assertions, and lifecycle | Implemented |
| Apache Maven | Dependency and build management | Implemented |
| Selenium PageFactory | Page object initialization | Implemented |
| TestNG DataProvider | Parameterized testing | Implemented |
| Java Properties (`ConfigReader`) | Externalized config + JVM overrides | Implemented |
| `ThreadLocal` `BaseTest` | Per-thread WebDriver management | Implemented |
| `ScreenshotUtil` | Failure screenshot capture | Implemented |
| Selenium Manager | Browser driver management | Used by Selenium |
| Git and GitHub | Version control | In use |
| IntelliJ IDEA | Development environment | In use |
| ExtentReports / Allure | HTML test reporting | Planned |
| TestNG Listener (`TestListener`) | Report & failure hook integration | Planned |
| GitHub Actions | Continuous integration | Next step |

## ✨ Implemented Framework Features

- Page Object Model with `@FindBy` locators, `PageFactory`, and `WebDriverWait` explicit waits.
- Externalized configuration via `config.properties` and `ConfigReader` with `-D` system property overrides.
- `ThreadLocal<WebDriver>` lifecycle in `BaseTest` (`@BeforeMethod` / `@AfterMethod` with `alwaysRun = true`).
- Centralized `DriverFactory` supporting Chrome, Firefox, Edge, and headless mode (`-Dheadless=true`).
- Positive and negative authentication tests driven by `LoginTestData` (`@DataProvider`).
- `ScreenshotUtil` helper under `com.saucedemo.utils` for capturing failure screenshots.

## 🧪 Test Automation Coverage

| ID | Scenario | Chrome | Firefox | Edge |
|---|---|---|---|---|
| TC01 | Verify homepage title | Passed | Pending | Pending |
| TC02 | Login with valid credentials | Passed | Pending | Pending |
| TC03 | Login with invalid password | Passed | Pending | Pending |
| TC04 | Login with invalid username | Passed | Pending | Pending |
| TC05 | Login with locked-out user | Passed | Pending | Pending |

### Latest Verified Execution

**Date:** 20 December 2026  
**Browser:** Google Chrome (headless)  
**Runner:** Maven Surefire (`mvn test -Dtest=LoginpageTest -Dbrowser=chrome -Dheadless=true`)

| Metric | Result |
|---|---:|
| Total test invocations | 5 |
| Passed | 5 |
| Failed | 0 |
| Skipped | 0 |
| Pass rate | 100% |
| Maven build status | `BUILD SUCCESS` |

```text
Chrome Browser Selected
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 16.00 s -- in com.saucedemo.tests.LoginpageTest