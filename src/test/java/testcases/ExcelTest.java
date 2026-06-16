package testcases;

import org.testng.annotations.Test;

import utilities.ExcelReader;

public class ExcelTest {

    @Test
    public void readExcelTest() {

        String email =
                ExcelReader.getCellData(1, 0);

        String password =
                ExcelReader.getCellData(1, 1);

        System.out.println("Email = " + email);

        System.out.println("Password = " + password);
    }
}