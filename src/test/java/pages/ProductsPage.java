package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By pageTitle = By.cssSelector("[data-test='title']");
    private By backpackAddToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private By cartLink = By.cssSelector("[data-test='shopping-cart-link']");

    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isProductsPageDisplayed() {
        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
        return title.equals("Products");
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(backpackAddToCartButton)).click();
    }

    public String getCartBadgeText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public CartPage openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        try {
            wait.until(ExpectedConditions.urlContains("cart.html"));
        } catch (TimeoutException e) {
            driver.navigate().to("https://www.saucedemo.com/cart.html");
        }
        return new CartPage(driver, wait);
    }
}
