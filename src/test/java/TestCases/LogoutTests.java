package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.LoginPage;
import Pages.LogoutPage;

public class LogoutTests extends BaseTest {

    @Test
    public void logoutAfterLogin() {
        LoginPage login = new LoginPage(driver);
        login.openLoginModal();
        login.enterUsername("testuser");
        login.enterPassword("testpass");
        login.clickLogin();

        LogoutPage lp = new LogoutPage(driver);
        lp.clickLogout();
    }
}
