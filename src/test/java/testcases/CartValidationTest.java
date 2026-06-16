package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;

public class CartValidationTest extends BaseTest {

    @Test
    public void cartValidationTest() {

        setup();

        HomePage home = new HomePage(driver);
        home.addBookToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();

        String product = cart.getProductName();

        Assert.assertFalse(product.isEmpty());

        tearDown();
    }
}