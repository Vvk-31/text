package com.automation.utils;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LocalizationDataLoader {

    // language -> screen -> key -> value
    private static final Map<String, Map<String, Map<String, String>>> translations = new HashMap<>();

    /**
     * Load all .xlsx files from a folder on the classpath.
     * Put Excel files in: src/main/resources/excel
     * Call: LocalizationDataLoader.loadAllLanguages("excel");
     */
    public static void loadAllLanguages(String excelDirectoryOnClasspath) {
        File folder = getResourceFolder(excelDirectoryOnClasspath); // expects "excel"

        if (folder == null) {
            System.err.println("[ERROR] Excel directory not found on classpath: " + excelDirectoryOnClasspath);
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".xlsx"));

        if (files == null || files.length == 0) {
            System.err.println("[ERROR] No Excel files found in: " + folder.getAbsolutePath());
            return;
        }

        for (File excel : files) {
            try {
                System.out.println("[INFO] Loading: " + excel.getName());
                String language = extractLanguageName(excel.getName());

                // ExcelReader.readExcelFile(File) should return:
                // Map<screenName, Map<key, translation>>
                Map<String, Map<String, String>> langData = ExcelReader.readExcelFile(excel);
                translations.put(language, langData);

            } catch (Exception e) {
                System.err.println("[ERROR] Failed to load " + excel.getName() + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Resolve a directory from the classpath to a File.[web:28][web:63]
     */
    private static File getResourceFolder(String folderOnClasspath) {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        URL url = loader.getResource(folderOnClasspath);
        if (url == null) {
            return null;
        }
        try {
            return new File(url.toURI());
        } catch (URISyntaxException e) {
            System.err.println("[ERROR] Invalid URI for resource folder: " + folderOnClasspath);
            e.printStackTrace();
            return null;
        }
    }

    public static String extractLanguageName(String fileName) {
        String base = fileName;
        if (base.toLowerCase().endsWith(".xlsx")) {
            base = base.substring(0, base.length() - ".xlsx".length());
        }
        if (base.contains("_")) {
            return base.substring(base.indexOf("_") + 1).toLowerCase();
        }
        return base.toLowerCase();
    }

    public static Set<String> getLoadedLanguages() {
        return new HashSet<>(translations.keySet());
    }

    public static Set<String> getAllScreens() {
        Set<String> screens = new HashSet<>();
        for (Map<String, Map<String, String>> lang : translations.values()) {
            screens.addAll(lang.keySet());
        }
        return screens;
    }

    public static Map<String, String> getTranslations(String screen, String language) {
        Map<String, Map<String, String>> langData = translations.get(language);
        if (langData == null) {
            return new HashMap<>();
        }
        Map<String, String> screenMap = langData.get(screen);
        if (screenMap == null) {
            return new HashMap<>();
        }
        return new HashMap<>(screenMap);
    }
}
