package tests;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;

public class CatalogTest extends BaseTest {

    @Test(description = "TC-010 product overview lists products with name and price")
    public void productOverviewShowsProducts() {
        HomePage home = openHomePage();

        Assert.assertTrue(home.productCount() > 0, "Product grid should not be empty");
        List<String> names = home.productNames();
        Assert.assertEquals(names.size(), home.productCount(), "Every product card should show a name");
        for (String name : names) {
            Assert.assertFalse(name.isBlank(), "Product name must not be blank");
        }
        for (Double price : home.productPrices()) {
            Assert.assertTrue(price > 0, "Product price should be greater than 0 but was " + price);
        }
    }

    @Test(description = "TC-011 search returns only matching products")
    public void searchReturnsOnlyMatchingProducts() {
        HomePage home = openHomePage().search("pliers");

        List<String> names = home.productNames();
        Assert.assertFalse(names.isEmpty(), "Search should return at least one product");
        for (String name : names) {
            Assert.assertTrue(name.toLowerCase().contains("pliers"),
                    "Search result does not match the term: " + name);
        }
    }

    @Test(description = "TC-012 sort by price low to high orders the grid ascending")
    public void sortByPriceAscending() {
        HomePage home = openHomePage().sortByPriceLowToHigh();

        List<Double> prices = home.productPrices();
        List<Double> expected = new ArrayList<>(prices);
        expected.sort(Comparator.naturalOrder());
        Assert.assertEquals(prices, expected, "Prices should be in ascending order");
    }

    @Test(description = "TC-013 sort by name Z to A orders the grid descending")
    public void sortByNameDescending() {
        HomePage home = openHomePage().sortByNameZToA();

        List<String> names = home.productNames();
        List<String> expected = new ArrayList<>(names);
        expected.sort(Comparator.reverseOrder());
        Assert.assertEquals(names, expected, "Names should be in descending alphabetical order");
    }
}
