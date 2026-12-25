# Mobile Automation — Appium + Java + TestNG (Android Native)

Native Android automation for the ApiDemos sample app using Appium 2, Java 17, TestNG and Maven. Screen-object pattern.

By [Syed Irfan](https://github.com/syedirfan-sdet) — Senior QA Automation Engineer / SDET.

## Coverage
- App launches to ApiDemos home
- Navigate Views -> Buttons and verify screen
- Navigate App -> Alert Dialogs, open dialog, dismiss it
- Back navigation returns to previous screen

## Prerequisites
- JDK 17+, Maven 3.9+, Node.js, Appium 2 (`npm i -g appium`, `appium driver install uiautomator2`)
- Android SDK + emulator or real device with USB debugging
- ApiDemos APK placed at `apps/ApiDemos-debug.apk` (not committed) or set `-Dapp.path=...`

## Run
```bash
appium
mvn test -Ddevice.name=emulator-5554
```
Config: `src/test/resources/config.properties` (server URL, platform, device, app path/package/activity).
