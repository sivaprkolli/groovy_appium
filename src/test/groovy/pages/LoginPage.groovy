package pages

import io.appium.java_client.AppiumBy

class LoginPage {

    def driver

    LoginPage(driver) {
        this.driver = driver
    }

    def login(username, password) {
        driver.findElement(AppiumBy.accessibilityId("username")).sendKeys(username)
        driver.findElement(AppiumBy.accessibilityId("password")).sendKeys(password)
        driver.findElement(AppiumBy.accessibilityId("login")).click()
    }

    def getMessage() {
        return driver.findElement(AppiumBy.accessibilityId("message")).getText()
    }
}
