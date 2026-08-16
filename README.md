# UI Automation Framework — Selenium 4 + Java (Training Project)

Companion code for the 20-hour "UI Automation with Selenium 4" live training.
Every file is mapped to the day it's taught on. All tests run against
**https://www.saucedemo.com** — a free, stable, public demo site, so the
whole suite works out of the box with no signup or test-site hosting needed.

## Prerequisites
- JDK 11+
- Maven 3.6+ (needs normal internet access to download dependencies from Maven Central the first time)
- Google Chrome installed locally (WebDriverManager handles the driver binary automatically)
- Allure CLI (optional, only needed to view Allure reports locally: `allure serve target/allure-results`)

## How to run
```bash
mvn clean test                                    # runs testng.xml (Smoke + Full Regression)
mvn test -Pqa                                      # QA environment profile (headless by default)
mvn test -Pprod-smoke -Dheadless=false              # prod-smoke profile, visible browser
mvn test -Dtest=Day06_PageObjectModelTest
mvn test -Dtest=Day07_HybridDataDrivenTest          # CSV + JSON data-driven suite
```

After a run:
- Extent report → `test-output/ExtentReport.html` (open directly in a browser)
- Allure results → `target/allure-results` (run `allure serve target/allure-results` to view)
- Failure screenshots → `test-output/screenshots/`

## Project structure & which Day introduces each file

| Path | Day | What it teaches |
|---|---|---|
| `pom.xml` | 1, 5, 9, 10 | Dependencies, Surefire + testng.xml wiring, Maven profiles (`qa` / `prod-smoke`) |
| `src/main/resources/config.properties` | 5 | Externalized, environment-specific configuration |
| `utils/ConfigReader.java` | 5 | Singleton pattern + env-aware config reader |
| `utils/DriverManager.java` | 1, 4, 9, 10 | WebDriverManager, ThreadLocal driver, headless Chrome for CI |
| `pages/BasePage.java` | 6 | PageFactory.initElements(), reusable wait/click/type helpers |
| `pages/LoginPage.java` | 6 | @FindBy, chains into `InventoryPage` on success |
| `pages/InventoryPage.java` | 2, 3, 6 | Select-class dropdown, waits, chains into `CartPage` |
| `pages/CartPage.java` | 6 | Final page object in the chained flow |
| `utils/CSVDataReader.java` | 7 | OpenCSV → `Object[][]` for `@DataProvider` |
| `utils/JSONDataReader.java`, `OrderTestData.java` | 7 | Jackson deserialization of nested JSON test data |
| `src/test/resources/testdata/*.csv, *.json` | 7 | Sample hybrid data files |
| `utils/ExtentManager.java` | 8 | Singleton `ExtentReports`, per-thread `ExtentTest` |
| `utils/ScreenshotUtil.java` | 8 | Screenshot capture used on every test failure |
| `listeners/TestListener.java` | 4, 8 | `ITestListener` wiring Extent + Allure + auto-screenshots |
| `tests/BaseTest.java` | 5 | Shared driver setup/teardown for every test class |
| `tests/Day02_03_WaitsAndActionsTest.java` | 2, 3 | Explicit waits, Select class, Actions (hover) |
| `tests/Day06_PageObjectModelTest.java` | 6 | Fluent, chained POM test flow |
| `tests/Day07_HybridDataDrivenTest.java` | 7 | CSV-driven and JSON-driven `@DataProvider` tests |
| `testng.xml` | 4, 8, 10 | Listener registration, groups, `parallel="methods"` |
| `.github/workflows/selenium-suite.yml` | 9 | GitHub Actions: headless run on push/PR/nightly, cached deps, artifact upload |
| `Jenkinsfile` | 10 | Declarative Jenkins pipeline mirroring the Actions workflow |

## Notes for the trainer
- `DriverManager` defaults to headless Chrome (`headless=true` via `config.properties`
  read through `ConfigReader`); pass `-Dheadless=false` locally to watch the browser.
- The Actions-class and DevTools material from Day 3 is demonstrated via the hover
  example in `Day02_03_WaitsAndActionsTest`; drag-and-drop and CDP network
  interception are best shown live against a site with those specific widgets,
  since saucedemo.com doesn't include them.
- Swap `config.properties` and the Maven profiles to point at any real application
  once trainees are comfortable with the framework patterns.
