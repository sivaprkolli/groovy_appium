package pages

import io.appium.java_client.AppiumBy

class LoginPage {

    def driver

    LoginPage(driver) {
        this.driver = driver
    }

    // Navigate via hamburger menu → Sign In
    def navigateToSignIn() {
        driver.findElement(AppiumBy.accessibilityId("Menu")).click()
        driver.findElement(AppiumBy.androidUIAutomator('new UiSelector().text("Sign In")')).click()
    }

    // Select username from dropdown and enter password
    def enterCredentials(String username, String password) {
        driver.findElement(AppiumBy.androidUIAutomator('new UiSelector().text("UserName")')).click()
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"${username}\")")).click()

        def passwordField = driver.findElement(AppiumBy.androidUIAutomator('new UiSelector().text("Password")'))
        passwordField.click()
       // passwordField.sendKeys(password)
    }

    // Dismiss keyboard and tap Sign In button
    def submitLogin() {
        driver.hideKeyboard()
        driver.findElement(AppiumBy.androidUIAutomator('new UiSelector().text("Sign In")')).click()
    }

    // Full login flow in one call
    def login(String username, String password) {
        navigateToSignIn()
        enterCredentials(username, password)
        submitLogin()
    }
}
