package pages

import io.appium.java_client.AppiumBy

class ProductsPage {

    def driver

    ProductsPage(driver) {
        this.driver = driver
    }

    // Add the first product (index 0) to cart
    def addFirstProductToCart() {
        driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("Add to cart").instance(0)')
        ).click()
    }

    // Add a product by index (0-based)
    def addProductToCart(int index) {
        driver.findElement(
            AppiumBy.androidUIAutomator("new UiSelector().text(\"Add to cart\").instance(${index})")
        ).click()
    }

    // Open the cart via the cart icon in the toolbar
    def openCart() {
        driver.findElement(AppiumBy.accessibilityId("Cart")).click()
    }

    // Verify catalog is displayed
    def isCatalogDisplayed() {
        return driver.findElement(
            AppiumBy.androidUIAutomator('new UiSelector().text("50 Product(s) found.")')
        ).isDisplayed()
    }
}
