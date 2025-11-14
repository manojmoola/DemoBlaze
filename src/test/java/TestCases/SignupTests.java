package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.SignUpPage;

public class SignupTests extends BaseTest {

    @Test
    public void userSignup() {
        SignUpPage sp = new SignUpPage(driver);
        sp.openSignupModal();
        sp.enterUsername("newUser123");
        sp.enterPassword("test123");
        sp.clickSignup();
    }
}
