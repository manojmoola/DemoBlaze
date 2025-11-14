package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage {

    private WebDriver driver;

    // LOCATORS
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");
    private By okButton = By.xpath("//button[text()='OK']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    /** Fills the order form */
    public void fillDetails(String name, String country, String city,
                            String creditCard, String month, String year) {

        driver.findElement(nameField).sendKeys(name);
        driver.findElement(countryField).sendKeys(country);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(cardField).sendKeys(creditCard);
        driver.findElement(monthField).sendKeys(month);
        driver.findElement(yearField).sendKeys(year);
    }

    /** Click Purchase */
    public void submitOrder() {
        driver.findElement(purchaseButton).click();
        driver.findElement(okButton).click();
    }
}
