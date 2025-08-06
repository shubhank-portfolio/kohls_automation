package com.kohls.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtils {

    public static String getCellData(String sheetName, int rowNum, int colNum) throws Exception {
        FileInputStream fis = new FileInputStream("testdata/TestData.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);
        DataFormatter formatter = new DataFormatter();
        String cellData = formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
        workbook.close();
        fis.close();
        return cellData;
    }

    public static Object[][] getSheetData(String sheetName) throws Exception {
        FileInputStream fis = new FileInputStream("testdata/TestData.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rowCount - 1][colCount];

        for (int i = 1; i < rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = new DataFormatter().formatCellValue(sheet.getRow(i).getCell(j));
            }
        }

        workbook.close();
        fis.close();
        return data;
    }
}
