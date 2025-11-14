package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin() {
        LoginPage login = new LoginPage(driver);
        login.openLoginModal();
        login.enterUsername("testuser");
        login.enterPassword("testpass");
        login.clickLogin();
    }
}
