package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By loginBtnNav = By.id("login2");
    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginSubmitBtn = By.xpath("//button[text()='Log in']");
    private By closeBtn = By.xpath("//div[@id='logInModal']//button[text()='Close']");

    // Actions
    public void openLoginModal() {
        driver.findElement(loginBtnNav).click();
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginSubmitBtn).click();
    }

    public void closeLoginModal() {
        driver.findElement(closeBtn).click();
    }

    public void login(String username, String password) {
        openLoginModal();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
