package pages

import io.appium.java_client.AppiumBy
import org.openqa.selenium.By

class CheckoutPage {

    def driver

    CheckoutPage(driver) {
        this.driver = driver
    }

    // Fill all shipping address fields by index (EditText[1..5])
    def fillShippingAddress(String firstName, String lastName,
                            String address, String state, String postalCode) {
        fillField(1, firstName)
        fillField(2, lastName)
        fillField(3, address)
        fillField(4, state)
        fillField(5, postalCode)
    }

    // Fill a field by its 1-based xpath index using setValue (clears first)
    private def fillField(int index, String value) {
        def field = driver.findElement(
            By.xpath("(//android.widget.EditText)[${index}]")
        )
        field.clear()
        field.sendKeys(value)
    }

    // Tap Submit Order
    def submitOrder() {
        driver.hideKeyboard()
        driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("Submit Order")')
        ).click()
    }

    // Verify success message
    def isOrderPlaced() {
        return driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("Order successfully placed!")')
        ).isDisplayed()
    }

    // Get confirmation message text
    def getConfirmationMessage() {
        return driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().textContains("Your order has been received")')
        ).getText()
    }
}
