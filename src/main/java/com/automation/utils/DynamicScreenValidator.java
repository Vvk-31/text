package com.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.*;

public class DynamicScreenValidator {

    public static class ValidationResult {
        public String key;
        public String expected;
        public String actual;
        public String status;
        public String message;
    }

    public static Map<String, ValidationResult> validate(AndroidDriver driver, String screen, String language) {

        Map<String, ValidationResult> validationMap = new LinkedHashMap<>();

        // Load expected translations
        Map<String, String> expectedMap = LocalizationDataLoader.getTranslations(screen, language);

        // Extract all visible text from screen
        List<WebElement> elements = driver.findElements(By.xpath("//*"));

        Set<String> actualTexts = new HashSet<>();
        for (WebElement el : elements) {
            try {
                String txt = el.getText().trim();
                if (!txt.isEmpty()) actualTexts.add(txt);
            } catch (Exception ignored) {}
        }

        // Validate
        for (Map.Entry<String, String> expectedEntry : expectedMap.entrySet()) {

            ValidationResult result = new ValidationResult();
            result.key = expectedEntry.getKey();
            result.expected = expectedEntry.getValue();
            result.actual = actualTexts.contains(expectedEntry.getValue())
                    ? expectedEntry.getValue()
                    : "<NOT FOUND>";

            if (result.actual.equals(result.expected)) {
                result.status = "PASS";
                result.message = "Text matches";
            } else {
                result.status = "FAIL";
                result.message = "Expected: '" + result.expected + "' but not found on screen.";
            }

            validationMap.put(result.key, result);
        }

        return validationMap;
    }
}
