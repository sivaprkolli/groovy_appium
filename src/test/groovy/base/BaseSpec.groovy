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
       // options.setUdid(config.udid)
       // options.setUdid("emulator-5584")
        options.setCapability("appium:newCommandTimeout", 120)
        options.setCapability("appium:ignoreHiddenApiPolicyError", true)

        // DroidSim compatibility — skip steps that require unsupported ADB shell commands
        // (am start-activity, appops, chained commands via ; are not supported on droidsim adbd)
        options.setCapability("appium:skipServerInstallation", true)
        options.setCapability("appium:skipDeviceInitialization", true)
        options.setCapability("appium:skipUnlock", true)
        options.setCapability("appium:disableWindowAnimation", true)
        // Prevent Appium setting hidden_api_policy entirely so teardown never tries
        // to restore it with chained ';' commands that DroidSim blocks
        options.setCapability("appium:skipLogcatCapture", true)
        // Don't reinstall/upgrade io.appium.settings if it is already on the device
        options.setCapability("appium:noReset", true)
        options.setCapability("appium:dontStopAppOnReset", true)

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
