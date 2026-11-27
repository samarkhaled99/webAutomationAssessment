# Web Automation Assessment

Selenium-based UI automation framework for the [Tealium Ecommerce Demo](https://ecommerce.tealiumdemo.com/), built using Java, TestNG, Maven, and Page Object Model (POM).

## Tech Stack

- Java 17
- Selenium WebDriver 4.52.0
- TestNG 7.10.2
- Maven
- Allure (allure-testng 2.29.0)
- Apache POI 5.3.0 (reads test data from Excel)
- Google Chrome, Microsoft Edge or Mozilla Firefox

## Project Structure

- **src/main/java/pages/** - Page Objects and BasePage
- **src/test/java/base/** - BaseTest (setup and teardown)
- **src/test/java/utilities/** - DriverFactory, PropertyReader, ExcelReader and UserHelper
- **src/test/java/tests/** - Test classes
- **src/test/resources/config.properties** - Browser, headless mode and base URL
- **src/test/resources/testdata.xlsx** - Test data (Key / Value sheet)
- **docs/Test_Cases.xlsx** - Manual test cases
- **docs/allure-report.html** - Allure report from the last run (opens without a server)
- **testng.xml** - TestNG suite configuration
- **pom.xml** - Maven dependencies and plugins

## Test Scenarios

- TC01 - Successful user registration
- TC02 - Registration with empty required fields
- TC03 - Registration with invalid email format
- TC04 - Successful login
- TC05 - Login with invalid credentials
- TC06 - Add Dorian Perforated Oxford shoes to the shopping cart

TC06 covers product navigation, price sorting, product selection, color and size selection, and cart validation.

Detailed test steps, test data, and expected results are available in `docs/Test_Cases.xlsx`.

## Setup

Prerequisites:

- JDK 17+
- Maven 3.9+
- Google Chrome (default), Microsoft Edge or Mozilla Firefox
- Internet connection

Clone the repository and build the project:

```
git clone https://github.com/samarkhaled99/WebAutomationAssessment.git
cd WebAutomationAssessment
mvn clean compile
```

## Test Execution

Run all tests:

```
mvn clean test
```

Run in headless mode:

```
mvn clean test -Dheadless=true
```

Run on another browser (chrome, edge or firefox). You can also change `browser` in `config.properties`:

```
mvn clean test -Dbrowser=edge
```

All 6 tests pass on Chrome, Edge, and Firefox. If a browser is not installed, Selenium Manager can download it automatically.

Run a specific test class:

```
mvn clean test -Dtest=LoginTests
```

Run a specific test method:

```
mvn clean test -Dtest=ShoppingCartTests#addDorianShoesToCart
```

Tests can also be executed from IntelliJ IDEA using the `All Tests` Run Configuration or `testng.xml`.

## Allure Report

Test results are generated in `target/allure-results`.

To open the report:

```
mvn allure:serve
```

The report includes test execution results, step details, and screenshots for failed tests.

A ready report from the last run is saved in `docs/allure-report.html`. You can open it directly in any browser, no Allure server is needed.

To regenerate it after running the tests (the first command also downloads the Allure tool into the `.allure` folder):

```
mvn allure:report
.allure/allure-2.32.0/bin/allure generate --single-file --clean target/allure-results -o target/allure-single
```

Then copy `target/allure-single/index.html` to `docs/allure-report.html`. On Windows, use `allure.bat` instead of `allure`.

## Framework Design

- Page Object Model separates page interactions from test assertions.
- `BasePage` contains reusable Selenium actions and explicit waits.
- `BaseTest` manages browser initialization, teardown, and failure screenshots.
- `DriverFactory` creates the browser set in `config.properties`.
- `UserHelper` handles test user creation and unique email generation.
- Test data is kept in `testdata.xlsx` and read by `ExcelReader`. Framework settings are in `config.properties`.
- Each test uses a new browser session to maintain test independence.
- Selenium Manager downloads the right driver for each browser automatically.

## Tool Selection

- Selenium WebDriver - Browser automation with cross-browser support.
- TestNG - Test execution, assertions, setup/teardown, and suite management.
- Maven - Dependency management and consistent test execution.
- Allure - Test reporting with execution steps and failure evidence.
- Apache POI - Reads test data from Excel, so data can be changed without touching the code.
- POM - Better code reuse, maintainability, and separation of responsibilities.

## ROI

- Selenium, TestNG, Maven, Allure, and Apache POI are free and open source, so there is no license cost.
- The 6 scenarios run in a few minutes instead of being tested manually every time.
- Adding a new scenario only needs a page method and a test method, so the framework is easy to extend and maintain.
