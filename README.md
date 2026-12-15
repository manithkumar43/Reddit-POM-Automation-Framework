# POMReddit

POMFramework-style Java UI automation project with Gradle, Selenium 4, TestNG, and Extent Reports.

## Run

On Windows, from the project root:

```powershell
.\gradlew.bat :app:test
```

The wrapper downloads Gradle on first use; Gradle downloads project dependencies. Configure the browser and base URL in `app/src/test/resources/config.properties`.

## Add generated tests

Put Page Objects in `app/src/test/java/pomframework/pages/` and TestNG classes in `app/src/test/java/pomframework/tests/`. Page Objects should extend `BasePage`; test classes should extend `BaseTest`. Replace all TODO locator placeholders with inspected selectors before running.

Extent report: `app/test-output/ExtentReport.html`. Failure screenshots: `app/test-output/screenshots/`.

## Excel-driven tests

The framework includes Apache POI 5.5.1 and a workbook at app/src/test/resources/testdata/TestData.xlsx. The Reddit login test uses the `loginData` TestNG data provider, which reads the `username` and `password` columns from the `LoginData` sheet; it no longer reads credentials from environment variables. Put one test account per row. To use another workbook or sheet, pass `-DtestDataFile=/path/to/data.xlsx` and optionally `-DtestDataSheet=LoginData`. Keep real credentials and production data out of committed workbooks. The general-purpose `excelData` provider remains available for tests that need every column in a sheet.

## GitHub Actions

A workflow is included at .github/workflows/gradle.yml. It runs the Gradle TestNG suite on pushes, pull requests, and manual dispatch, and uploads available test reports. It sets HEADLESS=true for hosted runners. Review the workflow action versions against your organization dependency policy before enabling it.


## Verify the framework

Run the included CaseCraftSampleTest from the project root with .\gradlew.bat :app:test on Windows or ./gradlew :app:test on macOS/Linux. The test uses the configured browser and baseUrl through BaseTest, checks that the opened page has a title, and is reported by the existing TestNG listener. Review app/build/reports/tests/test/index.html and app/test-output/ExtentReport.html. This is a connectivity and framework smoke check, not an application login test.

The optional CaseCraftLoginPage shows where application-specific login selectors and actions belong.
