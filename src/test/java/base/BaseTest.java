package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import utilities.ConfigReader;
import utilities.WaitUtility;

public class BaseTest {

    public static WebDriver driver;

    public static Logger log =
            LogManager.getLogger(BaseTest.class);

    public void setup() {

        ConfigReader config = new ConfigReader();

        log.info("Browser Starting");

        String browser = config.getBrowser();

        if(browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        }
        else if(browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        }
        else {

            driver = new ChromeDriver();

        }

        driver.manage().window().maximize();

        driver.get(config.getUrl());

        log.info("URL Opened Successfully");

        WaitUtility.waitForPageLoad(driver);

        log.info("Page Loaded Successfully");
    }

    public void tearDown() {

        if(driver != null) {

            driver.quit();

            log.info("Browser Closed");
        }
    }
}