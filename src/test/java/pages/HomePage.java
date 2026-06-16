package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText="Books")
    WebElement booksMenu;

    @FindBy(xpath="(//input[@value='Add to cart'])[1]")
    WebElement addToCartBtn;

    @FindBy(id="small-searchterms")
    WebElement searchBox;

    @FindBy(css="input.search-box-button")
    WebElement searchBtn;

    public void addBookToCart() {

        booksMenu.click();
        addToCartBtn.click();
    }

    public void searchProduct(String product) {

        searchBox.sendKeys(product);
        searchBtn.click();
    }
}