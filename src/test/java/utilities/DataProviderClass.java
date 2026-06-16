package utilities;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "loginData")

    public Object[][] getData() {

        int rows = ExcelReader.getRowCount();

        Object[][] data = new Object[rows][2];

        for (int i = 1; i <= rows; i++) {

            data[i - 1][0] =
                    ExcelReader.getCellData(i, 0);

            data[i - 1][1] =
                    ExcelReader.getCellData(i, 1);
        }

        return data;
    }
}