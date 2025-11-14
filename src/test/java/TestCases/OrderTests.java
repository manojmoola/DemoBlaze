package TestCases;

import org.testng.annotations.Test;
import base.BaseTest;
import Pages.CartPage;
import Pages.OrderPage;
import Pages.ProductPage;
import Pages.ProductDetailsPage;

public class OrderTests extends BaseTest {

    @Test
    public void placeOrderSuccessfully() {
        ProductPage pp = new ProductPage(driver);
        pp.clickFirstProduct();

        ProductDetailsPage pd = new ProductDetailsPage(driver);
        pd.addToCart();

        CartPage cp = new CartPage(driver);
        cp.openCart();
        cp.verifyProductInCart();
        cp.clickPlaceOrder();

        OrderPage op = new OrderPage(driver);
        op.fillDetails("John", "USA", "NYC", "1111 2222 3333 4444", "Dec", "2028");
        op.submitOrder();
    }
}
