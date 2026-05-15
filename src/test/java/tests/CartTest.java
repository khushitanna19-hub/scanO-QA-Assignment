package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyProductCanBeAddedToCart() {
        LoginPage loginPage = new LoginPage(driver, wait);
        ProductsPage productsPage = loginPage.login("standard_user", "secret_sauce");

        productsPage.addBackpackToCart();

        Assert.assertEquals(productsPage.getCartBadgeText(), "1", "Cart badge should show one product.");

        CartPage cartPage = productsPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page should be displayed.");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Selected product should be available in cart.");
    }
}
