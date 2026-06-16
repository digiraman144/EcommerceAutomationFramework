package testcases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.DataProviderClass;

public class LoginDataDrivenTest extends BaseTest {

    @Test(
        dataProvider = "loginData",
        dataProviderClass = DataProviderClass.class)

    public void loginTest(
            String email,
            String password) {

        System.out.println(
                "Email = " + email);

        System.out.println(
                "Password = " + password);

        setup();

        LoginPage lp =
                new LoginPage(driver);

        lp.login(email, password);

        tearDown();
    }
}