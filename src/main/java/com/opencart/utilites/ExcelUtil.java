package com.opencart.utilites;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    public static String getCellData(
            int row,
            int col) {

        try {

            FileInputStream fis =
                    new FileInputStream(
                    "src/test/resources/testdata.xlsx");

            XSSFWorkbook wb =
                    new XSSFWorkbook(fis);

            XSSFSheet sheet =
                    wb.getSheet("Sheet1");

            String data =
                    sheet.getRow(row)
                    .getCell(col)
                    .toString();

            wb.close();

            return data;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return "";
    }
}