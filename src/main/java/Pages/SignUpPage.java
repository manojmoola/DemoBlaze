package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage {

    private WebDriver driver;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By signupBtnNav = By.id("signin2");
    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");
    private By signupSubmitBtn = By.xpath("//button[text()='Sign up']");
    private By closeBtn = By.xpath("//div[@id='signInModal']//button[text()='Close']");

    // Actions
    public void openSignupModal() {
        driver.findElement(signupBtnNav).click();
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickSignup() {
        driver.findElement(signupSubmitBtn).click();
    }

    public void signup(String username, String password) {
        openSignupModal();
        enterUsername(username);
        enterPassword(password);
        clickSignup();
    }
}
