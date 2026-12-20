# Selenium TestNG Automation Framework

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.52.0-43B02A)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-red)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)
![Chrome Tests](https://img.shields.io/badge/Chrome_Tests-5%2F5_Passed-brightgreen)
![Status](https://img.shields.io/badge/Status-Active_Development-yellow)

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
| Java Properties (`ConfigReader` + `config.properties`) | Configuration management & JVM overrides | Implemented |
| `ScreenshotUtil` | Failure screenshot capture | Implemented |
| ExtentReports / Allure Reports | Test reporting | Planned |
| Log4j2 | Structured logging | Planned |
| GitHub Actions (`.github/workflows/ci.yml`) | Continuous integration | Implemented |

## ✨ Implemented Framework Features

- Page Object Model with private WebElements and `@FindBy` locators.
- PageFactory initialization and reusable login methods.
- Positive and negative authentication tests with exact error-message assertions.
- External TestNG DataProvider using `Object[][]`.
- Reusable `BaseTest` with `ThreadLocal<WebDriver>` lifecycle and cleanup.
- Centralized `DriverFactory` supporting Chrome, Firefox and Edge initialization with headless (`-Dheadless=true`) and Linux CI sandbox flags.
- Static factory method returning the `WebDriver` interface.
- `IllegalArgumentException` for unsupported browser names.
- Externalized configuration via `ConfigReader` and `config.properties` with JVM property overrides.
- Failure screenshot helper (`ScreenshotUtil`).
- Independent browser initialization for each test invocation during sequential execution.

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
**Runner:** Apache Maven / Surefire & GitHub Actions

| Metric | Result |
|---|---:|
| Total test invocations | 5 |
| Passed | 5 |
| Failed | 0 |
| Skipped | 0 |
| Pass rate | 100% |
| Process exit code | 0 |

```text
Chrome Browser Selected
Expected Title : Swag Labs
Actual Title : Swag Labs

===============================================
TestSuite
Total tests run: 5, Passes: 5, Failures: 0, Skips: 0
===============================================
