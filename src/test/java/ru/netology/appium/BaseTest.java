package ru.netology.appium;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.net.URI;

public class BaseTest {
    protected AndroidDriver driver;

    private static final String APP_PACKAGE  = "ru.netology.testing.uiautomator";
    private static final String APP_ACTIVITY = "ru.netology.testing.uiautomator.MainActivity";

    @BeforeEach
    void setUp() throws Exception {
        String udid = System.getProperty("udid", "emulator-5554");
        String deviceName = System.getProperty("device.name", "Android");

        UiAutomator2Options opts = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(deviceName)
                .setUdid(udid)
                .setAppPackage(APP_PACKAGE)
                .setAppActivity(APP_ACTIVITY)
                .amend("noReset", true)
                .amend("newCommandTimeout", 120)
                .amend("appWaitActivity", "*");

        driver = new AndroidDriver(URI.create("http://127.0.0.1:4723").toURL(), opts);

        try { driver.terminateApp(APP_PACKAGE); } catch (Exception ignore) {}
        driver.activateApp(APP_PACKAGE);
       
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}
