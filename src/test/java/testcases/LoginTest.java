package testcases;

import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.ExtentReports;

import base.BaseTest;
import pages.LoginPage;
import utilities.ExtentManager;

@Listeners(listeners.TestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        ExtentReports extent = ExtentManager.getReport();

        extent.createTest("Login Test");

        setup();

        LoginPage lp = new LoginPage(driver);

        lp.login("test@test.com", "123456");


        extent.flush();

        tearDown();
    }
}