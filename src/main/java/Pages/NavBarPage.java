package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavBarPage {

    private WebDriver driver;

    public NavBarPage(WebDriver driver) {
        this.driver = driver;
    }

    private By home = By.xpath("//a[text()='Home ']");
    private By cart = By.id("cartur");
    private By contact = By.xpath("//a[text()='Contact']");
    private By login = By.id("login2");
    private By signup = By.id("signin2");
    private By logout = By.id("logout2");

    public void goHome()
    { 
    	driver.findElement(home).click(); 
    	}

    public void goToCart()
    {
    	driver.findElement(cart).click(); 
    	}

    public void openContact()
    {
    	driver.findElement(contact).click(); 
    	}

    public void openLogin() 
    {
    	driver.findElement(login).click(); 
    	}

    public void openSignup() 
    { 
    	driver.findElement(signup).click(); 
    }

    public void logout()
    {
    	driver.findElement(logout).click();
    	}
}
