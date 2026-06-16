package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText="Log in")
    WebElement loginLink;

    @FindBy(id="Email")
    WebElement email;

    @FindBy(id="Password")
    WebElement password;

    @FindBy(css="input.login-button")
    WebElement loginBtn;

    public void login(String user,String pass) {

        loginLink.click();

        email.sendKeys(user);

        password.sendKeys(pass);

        loginBtn.click();
    }
}