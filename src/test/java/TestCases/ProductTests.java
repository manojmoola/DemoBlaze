package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.ProductPage;

public class ProductTests extends BaseTest {

    @Test
    public void navigateThroughProducts() {
        ProductPage pp = new ProductPage(driver);
        pp.clickPhonesCategory();
        pp.clickLaptopsCategory();
        pp.clickMonitorsCategory();
    }
}
