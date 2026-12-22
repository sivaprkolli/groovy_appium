package specs

import base.BaseSpec
import pages.LoginPage
import pages.ProductsPage
import pages.CartPage
import pages.CheckoutPage

class ShoppingSpec extends BaseSpec {

    def "Full E2E: Login, add product to cart and complete checkout"() {

        given: "User is on the product catalog"
        def loginPage    = new LoginPage(driver)
        def productsPage = new ProductsPage(driver)
        def cartPage     = new CartPage(driver)
        def checkoutPage = new CheckoutPage(driver)

        when: "User logs in via menu"
        loginPage.login("demouser", "testingfun99")

        then: "Product catalog is displayed after login"
       // productsPage.isCatalogDisplayed()

        when: "User adds the first product to cart and opens the bag"
        productsPage.addFirstProductToCart()
        productsPage.openCart()

        then: "Cart sheet is visible with correct item"
        cartPage.isCartDisplayed()

        when: "User proceeds to checkout"
        cartPage.checkout()

        and: "User fills in shipping address and submits"
        checkoutPage.fillShippingAddress(
            "Demo",
            "User",
            "123 Main Street",
            "California",
            "90001"
        )
        checkoutPage.submitOrder()

        then: "Order confirmation is shown"
        checkoutPage.isOrderPlaced()
        checkoutPage.getConfirmationMessage().contains("Your order has been received")
    }
}
