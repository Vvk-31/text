package com.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.util.*;

public class ExcelReader {

    public static Map<String, Map<String, String>> readExcelFile(File file) throws Exception {

        Map<String, Map<String, String>> screenMap = new HashMap<>();

        FileInputStream fis = new FileInputStream(file);
        Workbook workbook = new XSSFWorkbook(fis);

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {

            Sheet sheet = workbook.getSheetAt(i);
            String screenName = sheet.getSheetName();

            Map<String, String> translations = new HashMap<>();

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // skip header

                Cell keyCell = row.getCell(0);
                Cell valueCell = row.getCell(1);

                if (keyCell == null) continue;

                String key = keyCell.getStringCellValue().trim();
                String value = (valueCell == null) ? "" : valueCell.getStringCellValue().trim();

                translations.put(key, value);
            }

            screenMap.put(screenName, translations);
        }

        workbook.close();
        fis.close();

        return screenMap;
    }
}
