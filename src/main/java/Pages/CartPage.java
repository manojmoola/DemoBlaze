package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ===== LOCATORS =====
    private By cartLink = By.id("cartur");
    private By cartItemRows = By.cssSelector("#tbodyid tr");
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");

    // ===== CONSTRUCTOR =====
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    // ===== ACTIONS =====

    /** Opens cart & waits for cart table to be visible */
    public void openCart() {
        driver.findElement(cartLink).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
    }

    /** Validates at least one item exists in cart */
    public void verifyProductInCart() {
        List<WebElement> items = driver.findElements(cartItemRows);

        // Wait 1 sec for dynamic load
        wait.withTimeout(Duration.ofSeconds(1));

        if (items.size() == 0) {
            throw new RuntimeException("Cart is empty! No products found.");
        }
    }

    /** Clicks 'Place Order' button safely */
    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }
}
