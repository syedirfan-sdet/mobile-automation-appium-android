# Test Plan — ApiDemos Android Native Automation

## 1. Objective
Validate ApiDemos native Android app navigation and dialogs with automated Mobile native functional automation (Appium UiAutomator2 + TestNG) tests, catching regressions early and giving fast, repeatable feedback on every change.

## 2. Scope
**In scope:** App launch, Views/Buttons navigation, Alert Dialogs open/dismiss, back navigation
**Out of scope:** production data, payment transactions with real money, performance/load testing, security penetration testing, third-party integrations beyond the demo app.

## 3. Test approach
- Page Object / screen-object pattern; tests contain assertions only, locators live in page classes.
- Data-driven where useful; independent tests (no order dependency); setup/teardown via base class/hooks.
- Smoke suite for every commit, full regression nightly / before release.
- Screenshots/logs captured on failure; HTML reports archived per run.

## 4. Test types
Mobile native functional automation (Appium UiAutomator2 + TestNG): functional positive/negative, boundary, usability of error messages, regression.

## 5. Environment
Android emulator API 33+ and one real device, Appium 2 server, UiAutomator2 driver
- Java 17, Maven 3.9+, Git. Test data: public demo accounts only, no real customer data.

## 6. Entry / exit criteria
**Entry:** Emulator/device online (adb devices), Appium server running, APK available
**Exit:** All smoke tests pass on emulator, no crash/ANR observed, report generated

## 7. Defect management
Log defects with steps, expected vs actual, screenshot/log, severity (Blocker/Critical/Major/Minor). Retest fix + regression around the fix before closure. No open Blocker/Critical at release.

## 8. Risks & mitigation
- Emulator slowness/flakiness: explicit waits, noReset config, retry once.
- Locator fragility: prefer accessibility id, then UiAutomator text.
- Device fragmentation: parameterise device/platform version in config.

## 9. Deliverables
Automated suite in this repo, test execution report, defect log, this test plan.

## 10. Schedule (sample)
Day 1: setup + smoke. Day 2-3: functional coverage. Day 4: negative/boundary + stabilise flaky tests. Day 5: regression run + report.
