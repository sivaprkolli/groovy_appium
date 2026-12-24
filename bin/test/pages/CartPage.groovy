package pages

import io.appium.java_client.AppiumBy

class CartPage {

    def driver

    CartPage(driver) {
        this.driver = driver
    }

    // Verify "Your Bag" bottom sheet is visible
    def isCartDisplayed() {
        return driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("Your Bag")')
        ).isDisplayed()
    }

    // Get total amount text e.g. "$799.00"
    def getTotalAmount() {
        return driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("Total Amount:")')
        ).getText()
    }

    // Proceed to checkout
    def checkout() {
        driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("Checkout")')
        ).click()
    }
}
