package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class AddToCartTest extends BaseTest {

    @Test
    public void testAddProductToCart() {

        HomePage home = new HomePage(driver);
        SearchResultsPage results = new SearchResultsPage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.search("MacBook");

        results.openProduct("MacBook");

        product.addToCart();
        Assert.assertTrue(product.isAddedToCart(), "Product not added to cart!");

        cart.openCart();
        Assert.assertTrue(cart.isProductPresent(), "Product not visible in cart!");
    }
}
