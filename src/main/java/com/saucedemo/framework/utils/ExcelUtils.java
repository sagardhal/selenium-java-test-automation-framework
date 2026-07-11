package com.saucedemo.framework.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelUtils {

    // Overload 1: Return as 2D String array
    public static String[][] getData(String filePath) throws Exception {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet("Sheet1"); // default sheet

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        String[][] data = new String[rows - 1][cols];
        for (int i = 1; i < rows; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = row.getCell(j).toString();
            }
        }
        wb.close();
        return data;
    }

    // Overload 2: Return as Map[]
    public static Map<String, String>[] getData(String filePath, boolean asMap) throws Exception {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet("Sheet1"); // default sheet

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        String[] headers = new String[cols];
        for (int j = 0; j < cols; j++) {
            headers[j] = sheet.getRow(0).getCell(j).toString();
        }

        @SuppressWarnings("unchecked")
        Map<String, String>[] data = new HashMap[rows - 1];

        for (int i = 1; i < rows; i++) {
            Row row = sheet.getRow(i);
            Map<String, String> rowData = new HashMap<>();
            for (int j = 0; j < cols; j++) {
                Cell cell = row.getCell(j);
                rowData.put(headers[j], cell != null ? cell.toString() : "");
            }
            data[i - 1] = rowData;
        }
        wb.close();
        return data;
    }
}
