package com.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class AppiumUtils {

    public static AndroidDriver initializeDriver() {

        try {

            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", "Android");
            caps.setCapability("automationName", "UiAutomator2");

            // UPDATE THESE TWO VALUES
            caps.setCapability("appPackage", "com.bajajconnect.ibhuat");
            caps.setCapability("appActivity", "com.bajajconnect.MainActivity");

            caps.setCapability("noReset", false);

            // FIXED — Correct URL
            URL appiumServerUrl = new URL("http://127.0.0.1:4723/wd/hub");

            return new AndroidDriver(appiumServerUrl, caps);

        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed: " + e.getMessage());
        }
    }
}


