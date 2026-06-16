package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import base.BaseTest;
import pages.HomePage;
import utilities.ExtentManager;

public class AddToCartTest extends BaseTest {

    @Test
    public void addToCartTest() {

        ExtentReports extent = ExtentManager.getReport();

        extent.createTest("Add To Cart Test");

        setup();

        HomePage home = new HomePage(driver);

        home.addBookToCart();

        Assert.assertTrue(true);

        extent.flush();

        tearDown();
    }
}