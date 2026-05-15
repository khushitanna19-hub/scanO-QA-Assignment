package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifySuccessfulCheckout() {
        LoginPage loginPage = new LoginPage(driver, wait);
        ProductsPage productsPage = loginPage.login("standard_user", "secret_sauce");

        productsPage.addBackpackToCart();
        CartPage cartPage = productsPage.openCart();
        CheckoutPage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterCheckoutInformation("Khush", "Tester", "560001");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!",
                "Order confirmation message should be displayed.");
    }
}
