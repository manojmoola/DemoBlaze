package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.ProductDetailsPage;
import Pages.ProductPage;

public class ProductDetailsTests extends BaseTest {

    @Test
    public void viewProductDetails() {
        ProductPage pp = new ProductPage(driver);
        pp.clickFirstProduct();

        ProductDetailsPage pd = new ProductDetailsPage(driver);

        // Correct method
        pd.isProductTitleDisplayed();

        pd.addToCart();
    }
}
