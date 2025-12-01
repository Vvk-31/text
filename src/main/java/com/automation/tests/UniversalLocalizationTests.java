package com.automation.tests;

import com.automation.utils.LocalizationDataLoader;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.Set;

public class UniversalLocalizationTests {

    /**
     * Load all Excel files once before any test in this class.
     * Expects files under: src/main/resources/excel/*.xlsx
     */
    @BeforeClass
    public void setUpLocalization() {
        // "excel" is the folder name on the classpath
        LocalizationDataLoader.loadAllLanguages("excel");

        // Optional sanity log
        Set<String> langs = LocalizationDataLoader.getLoadedLanguages();
        System.out.println("[INFO] Loaded languages: " + langs);
        Assert.assertFalse(langs.isEmpty(),
                "No languages loaded from Excel – check resources/excel folder.");
    }

    /**
     * DataProvider that returns one row per language code,
     * e.g. ["english"], ["spanish_mexico"], etc.
     */
    @DataProvider(name = "languages")
    public Object[][] languages() {
        Set<String> loaded = LocalizationDataLoader.getLoadedLanguages();
        if (loaded == null || loaded.isEmpty()) {
            System.err.println("[WARN] No languages found in LocalizationDataLoader.");
            return new Object[0][0];
        }

        Object[][] data = new Object[loaded.size()][1];
        int i = 0;
        for (String lang : loaded) {
            data[i++][0] = lang;
        }
        return data;
    }

    /**
     * Example test that will run once per language returned
     * by the DataProvider.
     */
    @Test(dataProvider = "languages")
    public void testAllScreensLocalization(String language) {
        System.out.println("[INFO] Running localization test for language: " + language);

        // Get all screens seen across all languages
        Set<String> screens = LocalizationDataLoader.getAllScreens();
        Assert.assertFalse(screens.isEmpty(),
                "No screens found in localization data for language: " + language);

        for (String screen : screens) {
            Map<String, String> translations =
                    LocalizationDataLoader.getTranslations(screen, language);

            // Simple example assertion: screen must have at least one key
            Assert.assertFalse(
                    translations.isEmpty(),
                    "No translations found for screen '" + screen +
                            "' in language '" + language + "'"
            );

            // Here you would plug into your Appium flows:
            // 1. Navigate to 'screen'
            // 2. Fetch texts from UI
            // 3. Compare UI text vs translations map
        }
    }
}
