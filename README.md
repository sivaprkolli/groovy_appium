# AppiumGroovySpock

A mobile test automation framework using Appium, Groovy, and Spock, following the Page Object Model (POM) pattern. Supports Android and iOS.

## Project Structure

```
AppiumGroovySpock/
├── build.gradle
├── settings.gradle
└── src/test/groovy/
    ├── base/
    │   └── BaseSpec.groovy       # Driver setup/teardown (Spock Specification base class)
    ├── pages/
    │   └── LoginPage.groovy      # Page Object for the Login screen
    └── specs/
        └── LoginSpec.groovy      # Spock feature specs for login scenarios
```

## Prerequisites

- **Java 11+** — required by Gradle and the Appium Java client
- **Gradle** — used to build and run tests (`gradle` on PATH, or use the Gradle wrapper if present)
- **Appium Server** — install via npm: `npm install -g appium`; then start with `appium`
- **Android or iOS device / emulator**
  - Android: install UiAutomator2 driver: `appium driver install uiautomator2`
  - iOS: install XCUITest driver: `appium driver install xcuitest`

## Configuration

Edit `src/test/groovy/base/BaseSpec.groovy` to match your environment:

```groovy
caps.setCapability("platformName", "Android")     // or "iOS"
caps.setCapability("automationName", "UiAutomator2") // or "XCUITest" for iOS
caps.setCapability("deviceName", "Android Device")   // your device name or UDID
caps.setCapability("app", "/path/to/app.apk")        // absolute path to your .apk or .ipa
```

For iOS, replace `AndroidDriver` with `IOSDriver` and update the import:

```groovy
import io.appium.java_client.ios.IOSDriver
```

## Running Tests

1. Start the Appium server:
   ```bash
   appium
   ```

2. Connect your device or start an emulator.

3. Run the tests:
   ```bash
   ./gradlew test
   ```

   Or, if you have Gradle installed globally:
   ```bash
   gradle test
   ```

## Done Check

All 6 source files must exist, the project must compile without errors (`gradle compileTestGroovy`), and this README must be present.
