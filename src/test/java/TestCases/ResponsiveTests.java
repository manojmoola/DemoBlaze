package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import org.openqa.selenium.Dimension;

public class ResponsiveTests extends BaseTest {

    @Test
    public void testMobileView() {
        driver.manage().window().setSize(new Dimension(375, 812));
        System.out.println("Mobile view tested");
    }

    @Test
    public void testTabletView() {
        driver.manage().window().setSize(new Dimension(768, 1024));
        System.out.println("Tablet view tested");
    }
}
