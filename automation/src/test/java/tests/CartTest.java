package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test(description = "TC-020 product added with quantity 2 appears in the cart with the right total")
    public void addedProductAppearsInCart() {
        HomePage home = loginAsCustomer();
        ProductPage product = home.openFirstProduct();
        String productName = product.name();
        double unitPrice = product.unitPrice();

        product.setQuantity(2).addToCart();
        CartPage cart = home.openCart();

        List<String> titles = cart.productTitles();
        Assert.assertEquals(titles, List.of(productName), "Cart should contain exactly the added product");
        Assert.assertEquals(cart.firstProductQuantity(), 2, "Cart quantity mismatch");
        Assert.assertEquals(cart.firstLinePrice(), unitPrice * 2, 0.001, "Line price should be unit price x 2");
        Assert.assertEquals(cart.cartTotal(), unitPrice * 2, 0.001, "Cart total should be unit price x 2");
    }

    @Test(description = "TC-021 continue shopping returns to the product overview")
    public void continueShoppingReturnsToCatalog() {
        HomePage home = loginAsCustomer();
        home.openFirstProduct().addToCart();

        HomePage catalog = home.openCart().continueShopping();

        Assert.assertTrue(catalog.currentUrl().endsWith("/"), "Expected the home URL but was " + catalog.currentUrl());
        Assert.assertTrue(catalog.productCount() > 0, "Product grid should be visible after continue shopping");
    }
}
