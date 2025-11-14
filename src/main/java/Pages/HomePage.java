package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By homeLink = By.xpath("//a[text()='Home ']");
    private By categoriesPhones = By.xpath("//a[text()='Phones']");
    private By categoriesLaptops = By.xpath("//a[text()='Laptops']");
    private By categoriesMonitors = By.xpath("//a[text()='Monitors']");

    public void clickHome() {
        driver.findElement(homeLink).click();
    }

    public void openPhonesCategory() {
        driver.findElement(categoriesPhones).click();
    }

    public void openLaptopsCategory() {
        driver.findElement(categoriesLaptops).click();
    }

    public void openMonitorsCategory() {
        driver.findElement(categoriesMonitors).click();
    }
}
