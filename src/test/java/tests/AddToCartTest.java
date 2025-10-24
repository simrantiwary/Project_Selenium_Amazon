package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class AddToCartTest extends BaseTest {

    @Test(groups = {"cart"})
    public void verifyAddToCartFunctionality() {
        HomePage home = new HomePage(driver);
        SearchResultsPage results = home.searchProduct("mouse");
        ProductPage product = results.openFirstResult();

        product.addToCart();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("cart"), "Product not added to cart!");
    }
}
