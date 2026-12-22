# AppiumGroovySpock

A mobile test automation framework using Appium, Groovy, and Spock, following the Page Object Model (POM) pattern. Supports Android and iOS.

---

## Project Structure

```
AppiumGroovySpock/
├── build.gradle                          # Dependencies and test runner config
├── settings.gradle                       # Project name
└── src/test/
    ├── resources/
    │   └── config.json                   # Device capabilities (edit before running)
    └── groovy/
        ├── base/
        │   └── BaseSpec.groovy           # Driver setup/teardown, implicit wait
        ├── pages/
        │   ├── LoginPage.groovy          # Menu → Sign In → credentials → submit
        │   ├── ProductsPage.groovy       # Add to cart, open cart icon
        │   ├── CartPage.groovy           # Verify bag, get total, tap Checkout
        │   └── CheckoutPage.groovy       # Fill shipping form, submit, verify confirmation
        └── specs/
            ├── LoginSpec.groovy          # Basic login test
            └── ShoppingSpec.groovy       # Full E2E: login → cart → checkout
```

---

## Prerequisites

| Requirement | Version | Notes |
|-------------|---------|-------|
| Java | 11+ | Required by Gradle and Appium Java client |
| Gradle | Any recent | Use `gradle` on PATH |
| Node.js | 16+ | Required to install and run Appium |
| Appium | 2.x | `npm install -g appium` |
| UiAutomator2 driver | Latest | `appium driver install uiautomator2` |
| Android device / emulator | Android 10+ | Physical device or AVD |

---

## Configuration

All device capabilities are in `src/test/resources/config.json`. Edit this file before running — no code changes needed.

```json
{
  "platformName":      "Android",
  "platformVersion":   "13.0",
  "deviceName":        "Android Device",
  "automationName":    "UiAutomator2",
  "app":               "/absolute/path/to/your.apk",
  "dfBuild":           "1.0.0",
  "appPackage":        "com.example.app",
  "appWaitActivity":   "com.example.app.MainActivity",
  "udid":              "YOUR_DEVICE_UDID"
}
```

Get your device UDID with:
```bash
adb devices
```

---

## Execution Commands

### 1. Start the Appium Server

Appium must be running before any test can create a driver session.

```bash
appium
```

Appium starts on `http://127.0.0.1:4723` by default. You should see:
```
Appium REST http interface listener started on 0.0.0.0:4723
```

To start on a custom port:
```bash
appium --port 4724
```
> If you change the port, also update the URL in `BaseSpec.groovy`.

---

### 2. Verify Device / Emulator is Connected

```bash
adb devices
```

Expected output:
```
List of devices attached
R5CXA22VJ2F    device
```

If the device shows `unauthorized`, accept the USB debugging prompt on the device.

---

### 3. Compile Only (no tests)

Useful to catch syntax errors before running against a device:

```bash
gradle compileTestGroovy
```

---

### 4. Run All Tests

```bash
gradle test
```

Gradle detects no changes on a second run and skips execution (UP-TO-DATE). To force a fresh run every time:

```bash
gradle test --rerun-tasks
```

Or clean the previous test results first:

```bash
gradle cleanTest test
```

---

### 5. Run a Specific Spec

Run only the full E2E shopping flow:

```bash
gradle test --tests "specs.ShoppingSpec"
```

Run only the login test:

```bash
gradle test --tests "specs.LoginSpec"
```

Run a specific feature (test method) by name:

```bash
gradle test --tests "specs.ShoppingSpec.Full E2E: Login, add product to cart and complete checkout"
```

---

### 6. Run with Verbose Logging

Print each test name and result to the console as tests execute:

```bash
gradle test --info
```

For full debug output including Appium HTTP traffic:

```bash
gradle test --debug
```

---

### 7. View Test Report

After a run, Gradle generates an HTML report:

```bash
open build/reports/tests/test/index.html
```

The report shows pass/fail per spec, stack traces for failures, and execution time per test.

---

### 8. iOS (XCUITest)

To run against iOS, update `config.json`:

```json
{
  "platformName":    "iOS",
  "platformVersion": "17.0",
  "deviceName":      "iPhone 15",
  "automationName":  "XCUITest",
  "app":             "/absolute/path/to/your.ipa",
  "udid":            "YOUR_IOS_UDID"
}
```

And update `BaseSpec.groovy` to use `IOSDriver`:

```groovy
import io.appium.java_client.ios.IOSDriver
import io.appium.java_client.ios.options.XCUITestOptions

def options = new XCUITestOptions()
// set capabilities...
driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options)
```

Install the XCUITest driver:
```bash
appium driver install xcuitest
```

---

## Implicit Wait

All specs inherit a **15-second implicit wait** configured in `BaseSpec.groovy`:

```groovy
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15))
```

This means every `findElement` call will retry for up to 15 seconds before throwing `NoSuchElementException`, which handles loading delays and transitions without manual `Thread.sleep` calls.

---

## Page Object Summary

| Page | Key Methods |
|------|-------------|
| `LoginPage` | `login(username, password)`, `navigateToSignIn()`, `enterCredentials()`, `submitLogin()` |
| `ProductsPage` | `addFirstProductToCart()`, `addProductToCart(index)`, `openCart()`, `isCatalogDisplayed()` |
| `CartPage` | `isCartDisplayed()`, `getTotalAmount()`, `checkout()` |
| `CheckoutPage` | `fillShippingAddress(...)`, `submitOrder()`, `isOrderPlaced()`, `getConfirmationMessage()` |
