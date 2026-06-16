package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import base.BaseTest;
import pages.HomePage;
import pages.SearchPage;
import utilities.ExtentManager;

public class SearchTest extends BaseTest {

    @Test
    public void searchProductTest() {

        ExtentReports extent = ExtentManager.getReport();

        extent.createTest("Search Product Test");

        setup();

        HomePage home = new HomePage(driver);

        home.searchProduct("computer");

        SearchPage search = new SearchPage(driver);

        Assert.assertTrue(search.getTitle().length() > 0);

        extent.flush();

        tearDown();
    }
}