package specs

import base.BaseSpec
import pages.LoginPage

class LoginSpec extends BaseSpec {

    def "Verify successful login"() {

        given: "Login page is displayed"
        def loginPage = new LoginPage(driver)

        when: "User enters valid credentials"
        //loginPage.login("admin", "admin123")
        loginPage.navigateAndLogin();

        then: "User should login successfully"
        //loginPage.getMessage() == "Welcome"
    }
}
