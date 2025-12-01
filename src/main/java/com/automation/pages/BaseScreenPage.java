package com.automation.pages;

import com.automation.utils.DynamicScreenValidator;
import io.appium.java_client.android.AndroidDriver;

import java.util.Map;

public class BaseScreenPage {

    private final AndroidDriver driver;

    public BaseScreenPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public Map<String, DynamicScreenValidator.ValidationResult> validateScreen(
            String screenName,
            String language
    ) {
        return DynamicScreenValidator.validate(driver, screenName, language);
    }
}
