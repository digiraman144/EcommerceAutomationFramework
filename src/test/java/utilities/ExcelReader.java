package utilities;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static String getCellData(int row, int col) {

        try {

            FileInputStream fis =
                    new FileInputStream(
                    "src/test/resources/testdata.xlsx");

            XSSFWorkbook workbook =
                    new XSSFWorkbook(fis);

            XSSFSheet sheet =
                    workbook.getSheetAt(0);

            String value =
                    sheet.getRow(row)
                    .getCell(col)
                    .getStringCellValue();

            workbook.close();

            return value;

        } catch (Exception e) {

            e.printStackTrace();

            return "";
        }
    }

    public static int getRowCount() {

        try {

            FileInputStream fis =
                    new FileInputStream(
                    "src/test/resources/testdata.xlsx");

            XSSFWorkbook workbook =
                    new XSSFWorkbook(fis);

            XSSFSheet sheet =
                    workbook.getSheetAt(0);

            int rows = sheet.getLastRowNum();

            workbook.close();

            return rows;

        } catch (Exception e) {

            e.printStackTrace();

            return 0;
        }
    }
}