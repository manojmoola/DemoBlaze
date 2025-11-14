package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {

    private WebDriver driver;

    // Locator for Logout button
    private By logoutBtn = By.id("logout2");

    // Constructor
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    /** Clicks on the Logout button */
    public void clickLogout() {
        driver.findElement(logoutBtn).click();
    }

    /** Checks if logout button is visible */
    public boolean isLogoutDisplayed() {
        return driver.findElement(logoutBtn).isDisplayed();
    }
}
