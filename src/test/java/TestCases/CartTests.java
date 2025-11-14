package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.CartPage;
import Pages.ProductPage;
import Pages.ProductDetailsPage;

public class CartTests extends BaseTest {

    @Test
    public void addItemToCart() {
        ProductPage pp = new ProductPage(driver);
        pp.clickFirstProduct();

        ProductDetailsPage pd = new ProductDetailsPage(driver);
        pd.addToCart();

        CartPage cp = new CartPage(driver);
        cp.openCart();
        cp.verifyProductInCart();
    }
}
