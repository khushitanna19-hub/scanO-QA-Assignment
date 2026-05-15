package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By pageTitle = By.cssSelector("[data-test='title']");
    private By productName = By.cssSelector("[data-test='inventory-item-name']");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isCartPageDisplayed() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
        return title.equals("Your Cart") && driver.getCurrentUrl().contains("cart.html");
    }

    public boolean isProductInCart(String expectedProductName) {
        String actualProductName = wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
        return actualProductName.equals(expectedProductName);
    }

    public CheckoutPage clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        return new CheckoutPage(driver, wait);
    }
}
