# Hybrid UI Test Automation Framework

This repository contains a Java-based browser UI automation framework for exercising the [SauceDemo](https://www.saucedemo.com/) application. It combines the Page Object Model (POM) with data-driven TestNG tests, environment-specific configuration, reusable browser utilities, and HTML execution reporting.

The checked-in configuration targets a public demo site. The demo is shared, may change or be unavailable, and is not suitable for production or sensitive data. Use only accounts and environments approved for your testing.

## Purpose and benefits

The framework is intended to make UI regression checks repeatable and easier to extend:

- **Reusable page objects and components** keep locators and user actions separate from test assertions.
- **Data-driven login testing** runs multiple scenarios from an Excel workbook without duplicating test methods.
- **Environment selection** allows the target URL and browser settings to be selected through properties files.
- **Multiple browser options** are available for Chrome, Edge, and Firefox, including headless mode.
- **Per-test browser lifecycle** creates and closes a WebDriver for each test method; a `ThreadLocal` driver supports TestNG's parallel execution configuration.
- **Execution evidence** is recorded in an ExtentReports HTML report, with screenshots captured for passed and failed tests.
- **Build and dependency management** are handled by Maven, so the project can be built and run consistently from a command line or CI job.

The framework does not use Cucumber or a BDD feature-file layer. Its current tests are Java TestNG tests.

## Technology stack

| Technology | Use |
| --- | --- |
| Java 21 | Framework and test implementation |
| Maven | Build and dependency management |
| Selenium WebDriver 4.21.0 | Browser automation |
| TestNG 7.9.0 | Test execution, suites, assertions, and data providers |
| Apache POI 5.4.1 | Reading Excel test data |
| ExtentReports 5.1.0 | HTML test reporting |
| SLF4J and Log4j2 | Application and test logging |
| Chrome, Edge, or Firefox | Browser under test |

Dependency versions and plugins are declared in [`pom.xml`](pom.xml).

## Prerequisites

1. JDK 21 installed and available on `PATH`.
2. Apache Maven 3.x installed and available on `PATH`.
3. At least one supported browser installed: Chrome, Edge, or Firefox.
4. Network access to the selected application and, where required, Selenium Manager's browser-driver resolution.
5. Access to an approved test environment and non-sensitive test data.

Verify the Java and Maven installations:

```shell
java -version
mvn -version
```

Selenium 4 uses Selenium Manager to locate or resolve a compatible browser driver. A separately managed driver is not specified in this repository.

## Project structure

```text
.
├── pom.xml
├── README.md
├── suites/
│   ├── DataDrivenSuite.xml
│   ├── HybridSuite.xml
│   └── SimpleTestSuite.xml
├── src/
│   ├── main/
│   │   ├── java/FTH/
│   │   │   ├── Config/ConfigManager.java
│   │   │   ├── Driver/DriverFactory.java
│   │   │   ├── Listeners/TestListener.java
│   │   │   ├── Tests/BaseTests.java
│   │   │   ├── UI/
│   │   │   │   ├── Pages/
│   │   │   │   │   ├── InventoryPage.java
│   │   │   │   │   └── LoginPage.java
│   │   │   │   └── component/
│   │   │   │       ├── BasePage.java
│   │   │   │       ├── HeaderComponent.java
│   │   │   │       └── MenuComponent.java
│   │   │   └── Utils/
│   │   │       ├── ExcelReader.java
│   │   │       ├── ExtentReportManager.java
│   │   │       ├── LoggerUtil.java
│   │   │       ├── ScreenshotUtils.java
│   │   │       └── TestDataProvider.java
│   │   └── resources/config/
│   │       ├── qa.properties
│   │       ├── staging.properties
│   │       └── production.properties
│   └── test/
│       ├── java/FTH/Tests/
│       │   ├── DataDrivenTest.java
│       │   ├── InventoryTest.java
│       │   └── SampleTest.java
│       └── resources/
│           ├── log4j2.xml
│           └── testdata/LoginTestData.xlsx
├── reports/                 # Extent report and screenshots generated at runtime
└── logs/                    # Log files generated at runtime
```

### Main framework components

- **`ConfigManager`** loads `config/<env>.properties` from the classpath. The `env` system property selects the file and defaults to `qa`.
- **`DriverFactory`** creates Chrome, Edge, or Firefox based on configuration, applies headless mode when enabled, and stores the driver per thread.
- **`BaseTests`** starts the browser before each test method, navigates to `base.url`, and quits/removes the driver afterward.
- **`BasePage`** centralizes common Selenium actions and explicit-wait helpers. Page constructors receive the test's WebDriver.
- **`LoginPage` and `InventoryPage`** provide page-level operations for authentication and product/cart interactions. `HeaderComponent` and `MenuComponent` encapsulate reusable sections of the inventory page.
- **`TestDataProvider` and `ExcelReader`** load the `LoginData` worksheet and supply rows to TestNG.
- **`TestListener`, `ExtentReportManager`, and `ScreenshotUtils`** record test outcomes and attach screenshots to the HTML report.
- **`LoggerUtil` and `log4j2.xml`** configure class-based logging to the console and a rolling file.

## Execution flow

1. Maven compiles the Java sources and Surefire loads the specified TestNG XML suite.
2. TestNG starts a test method and invokes `BaseTests.setUp()`.
3. `ConfigManager` reads the selected environment properties; `DriverFactory` starts the configured browser and `BaseTests` opens `base.url`.
4. A test creates page objects and performs UI actions through their page/component methods. For data-driven tests, `TestDataProvider` reads workbook rows and TestNG invokes the test once per row.
5. `TestListener` records the result in ExtentReports and captures a screenshot for passed or failed tests.
6. `BaseTests.tearDown()` quits the browser and clears the current thread's driver reference. Maven/Surefire writes its own test results separately.

## Configuration and environments

Configuration files are on the classpath under `src/main/resources/config/`. Choose an environment with `-Denv=<name>`:

| Environment | File | Current state |
| --- | --- | --- |
| `qa` (default) | `qa.properties` | Targets SauceDemo and includes the demo account used by the non-data-driven login/inventory tests. |
| `staging` | `staging.properties` | Placeholder URL (`https://qa.example.com`); no credentials are defined. |
| `production` | `production.properties` | Placeholder URL (`https://qa.example.com`); no credentials are defined. |

Properties currently present:

| Property | Purpose |
| --- | --- |
| `base.url` | Application URL opened by test setup |
| `browser` | Browser name: `chrome`, `edge`, or `firefox` |
| `headless` | Enables headless browser mode when `true` |
| `username`, `password` | Account used by `SampleTest` and `InventoryTest` |
| `implicit.wait`, `explicit.wait` | Present in the properties files; the current `BasePage` uses a fixed 15-second explicit wait, so these values are not currently applied by the implementation. |

The default environment can be selected explicitly with `-Denv=qa`. Before using another environment, set its URL and any required authorized test credentials. Do not commit real passwords, tokens, or personal data to source control; use an approved secret-management mechanism for sensitive values.

## Test data

### Excel-backed login cases

The data provider reads `src/test/resources/testdata/LoginTestData.xlsx`, using the `LoginData` worksheet and skipping its first (header) row. The columns must follow the parameter order in `DataDrivenTest.validUser`:

| Position | Test parameter | Meaning |
| --- | --- | --- |
| 1 | `testcaseID` | Scenario identifier |
| 2 | `username` | Login username |
| 3 | `password` | Login password |
| 4 | `expectedResult` | Expected result string (`Pass` or `Fail`) |

Each remaining row is passed to the test as a separate invocation. Keep all four values in the same order and use credentials authorized for the selected environment. The workbook is loaded from the test classpath, rather than a path relative to the shell's working directory.

`DataDrivenTest.invalidUser` also contains a hard-coded invalid-login scenario. `InventoryTest` and `SampleTest` use the `username` and `password` properties rather than Excel.

## Running the tests

Run commands from the repository root so Maven can find `pom.xml` and the suite file. Surefire is configured to receive the suite path through the `suiteXmlFile` system property.

Run the inventory/cart test suite (includes the ExtentReports listener):

```shell
mvn clean test -DsuiteXmlFile=suites/SimpleTestSuite.xml -Denv=qa
```

Run the hybrid suite (Excel-driven login scenarios and invalid-login test, with the listener):

```shell
mvn clean test -DsuiteXmlFile=suites/HybridSuite.xml -Denv=qa
```

Run the data-driven suite:

```shell
mvn clean test -DsuiteXmlFile=suites/DataDrivenSuite.xml -Denv=qa
```

Select another configured browser or run headlessly by editing the selected environment's `browser` or `headless` properties. For example, set `browser=edge` and `headless=true` in the selected properties file.

The XML suites define their own test classes and parallel settings:

| Suite | Tests selected | Listener | Parallel settings |
| --- | --- | --- | --- |
| `SimpleTestSuite.xml` | `InventoryTest` | `TestListener` | Methods, 2 threads |
| `HybridSuite.xml` | `DataDrivenTest` | `TestListener` | Methods, 2 threads; data provider, 3 threads |
| `DataDrivenSuite.xml` | `DataDrivenTest` | None | Methods, 2 threads; data provider, 3 threads |

`SampleTest` is available as an example but is not included in the checked-in suites.

## Reports, screenshots, and logs

- **ExtentReports:** `reports/ExtentReport.html` (generated when a suite registers `TestListener`, such as `SimpleTestSuite.xml` or `HybridSuite.xml`).
- **Screenshots:** `reports/screenshots/`, named with the test name and a timestamp. The listener attempts capture for passed and failed tests.
- **Surefire results:** `target/surefire-reports/`.
- **Logs:** `logs/automation.log`; Log4j2 also rolls files into `logs/archive/`.

The Extent report is a fixed path and may be overwritten by a later execution. Surefire output and ExtentReports are separate result formats. Check the latest run's timestamps when reviewing retained report or screenshot files.

## Extending the framework

1. Add or update a TestNG test under `src/test/java/FTH/Tests`.
2. Put browser interactions and locators in an existing or new page object under `src/main/java/FTH/UI/Pages`; place shared page sections in `UI/component`.
3. Use `ConfigManager` for environment values. For row-based scenarios, add rows to the workbook and use a TestNG data provider, keeping worksheet columns aligned with test method arguments.
4. Add the test class to the appropriate XML suite under `suites/` if it should be part of a standard run. Include `FTH.Listeners.TestListener` in a suite when ExtentReports and listener screenshots are required.
5. Run the relevant suite and inspect both Surefire results and the Extent report.

## Troubleshooting

| Symptom | Checks |
| --- | --- |
| Configuration file not found | Use only `qa`, `staging`, or `production` for `-Denv`; confirm the matching file exists under `src/main/resources/config`. |
| Missing configuration property | Ensure the selected file defines every property required by the test. The checked-in staging and production files are placeholders and do not define login credentials. |
| Browser/driver fails to start | Confirm the selected browser is installed, the `browser` value is one of `chrome`, `edge`, or `firefox`, and Selenium Manager can access the required driver. |
| Excel workbook or sheet not found | Confirm `src/test/resources/testdata/LoginTestData.xlsx` is present and the worksheet is named `LoginData`. |
| Data-provider argument mismatch | Check that every workbook data row contains four cells in the documented parameter order. |
| Test is not run | Confirm its class is listed in the selected XML suite and pass that suite using `-DsuiteXmlFile=...`. |
| Extent report is missing | Use a suite that registers `FTH.Listeners.TestListener`; `DataDrivenSuite.xml` does not register it. |
| Demo test fails unexpectedly | Check SauceDemo availability, account validity, and whether the shared demo application has changed. |

## Current scope and known limitations

- The checked-in functional coverage is login validation and inventory/cart behavior on SauceDemo.
- The `staging` and `production` property files are placeholders, not ready-to-run target environments.
- `implicit.wait` and `explicit.wait` are present in configuration but are not consumed by the current implementation; `BasePage` currently initializes a fixed 15-second explicit wait.
- The dependencies include JSON and CSV libraries, but the current test cases do not use JSON or CSV test data.
- Browser execution and the public demo can be affected by external availability and should be treated as integration dependencies.
