package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class WaitUtility {

    public static void waitForPageLoad(WebDriver driver) {

        driver.manage()
              .timeouts()
              .implicitlyWait(Duration.ofSeconds(10));
    }
}