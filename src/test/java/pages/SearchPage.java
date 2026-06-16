package pages;

import org.openqa.selenium.WebDriver;

public class SearchPage {

    WebDriver driver;

    public SearchPage(WebDriver driver) {

        this.driver = driver;
    }

    public String getTitle() {

        return driver.getTitle();
    }
}