package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utilities.ScreenshotUtility;

public class TestListener extends BaseTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        ScreenshotUtility.captureScreenshot(
                driver,
                result.getName());
    }
}