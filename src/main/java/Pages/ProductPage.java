package Pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ===== LOCATORS =====
    private By allProducts = By.cssSelector(".card-title a");
    private By laptopsCategory = By.xpath("//a[text()='Laptops']");
    private By phonesCategory = By.xpath("//a[text()='Phones']");
    private By monitorsCategory = By.xpath("//a[text()='Monitors']");

    // ===== CATEGORY CLICKS =====
    public void clickLaptopsCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(laptopsCategory)).click();
    }

    public void clickPhonesCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(phonesCategory)).click();
    }

    public void clickMonitorsCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(monitorsCategory)).click();
    }

    // ===== CLICK FIRST PRODUCT =====
    public void clickFirstProduct() {
        // Wait until all product cards load
        wait.until(ExpectedConditions.visibilityOfElementLocated(allProducts));

        List<WebElement> products = driver.findElements(allProducts);

        if (products.size() == 0) {
            throw new RuntimeException("No products found on the page.");
        }

        products.get(0).click();
    }
}
