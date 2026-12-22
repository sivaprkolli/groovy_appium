package base

import spock.lang.Specification
import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.AppiumBy
import org.openqa.selenium.remote.DesiredCapabilities

class BaseSpec extends Specification {

    def driver

    def setup() {
        def caps = new DesiredCapabilities()
        caps.setCapability("platformName", "Android")
        caps.setCapability("automationName", "UiAutomator2")
        caps.setCapability("deviceName", "Android Device")
        caps.setCapability("app", "/path/to/app.apk")

        driver = new AndroidDriver(
            new URL("http://127.0.0.1:4723"),
            caps
        )
    }

    def cleanup() {
        driver?.quit()
    }
}
