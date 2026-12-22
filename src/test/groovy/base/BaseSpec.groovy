package base

import groovy.json.JsonSlurper
import spock.lang.Specification
import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import java.time.Duration

class BaseSpec extends Specification {

    def driver

    def setup() {
        def configFile = getClass().getClassLoader().getResourceAsStream("config.json")
        def config = new JsonSlurper().parse(configFile)

        def options = new UiAutomator2Options()
        options.setPlatformName(config.platformName)
        options.setPlatformVersion(config.platformVersion)
        options.setDeviceName(config.deviceName)
        options.setAutomationName(config.automationName)
        options.setApp(config.app)
        //options.setCapability("df:build", config.dfBuild)
        options.setAppPackage(config.appPackage)
        options.setAppWaitActivity(config.appWaitActivity)
        options.setUdid(config.udid)

        driver = new AndroidDriver(
            new URL("http://127.0.0.1:4723"),
            options
        )

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15))
    }

    def cleanup() {
        driver?.quit()
    }
}
