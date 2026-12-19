package pages;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * Product overview / home page (/). Holds the product grid, search, sort and the
 * cart link.
 */
public class HomePage extends BasePage {

    private static final By PRODUCT_CARDS = By.cssSelector("a.card[data-test^='product-']");
    private static final By PRODUCT_NAMES = By.cssSelector("a.card[data-test^='product-'] [data-test='product-name']");
    private static final By PRODUCT_PRICES = By.cssSelector("a.card[data-test^='product-'] [data-test='product-price']");

    private static final By SEARCH_INPUT = By.cssSelector("[data-test='search-query']");
    private static final By SEARCH_SUBMIT = By.cssSelector("[data-test='search-submit']");
    private static final By SORT_SELECT = By.cssSelector("[data-test='sort']");
    private static final By NAV_CART = By.cssSelector("[data-test='nav-cart']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String baseUrl) {
        driver.get(baseUrl + "/");
        return waitUntilLoaded();
    }

    public HomePage waitUntilLoaded() {
        visible(PRODUCT_CARDS);
        return this;
    }

    public int productCount() {
        return count(PRODUCT_CARDS);
    }

    public List<String> productNames() {
        return readUntilStable(this::readNames);
    }

    public List<Double> productPrices() {
        return readUntilStable(this::readPrices);
    }

    public CartPage openCart() {
        click(NAV_CART);
        return new CartPage(driver).waitUntilLoaded();
    }

    public ProductPage openFirstProduct() {
        click(PRODUCT_CARDS);
        waitUntil(driver -> driver.getCurrentUrl().contains("/product/"));
        return new ProductPage(driver).waitUntilLoaded();
    }

    /**
     * Types a search term, submits it and waits until the grid shows only products
     * whose name contains the term (case-insensitive).
     */
    public HomePage search(String term) {
        type(SEARCH_INPUT, term);
        click(SEARCH_SUBMIT);
        waitUntil(driver -> {
            try {
                List<String> names = readNames();
                return !names.isEmpty()
                        && names.stream().allMatch(name -> name.toLowerCase().contains(term.toLowerCase()));
            } catch (StaleElementReferenceException reRendering) {
                return false;
            }
        });
        return this;
    }

    /** Selects Price (Low - High) and waits until the grid is ordered by price ascending. */
    public HomePage sortByPriceLowToHigh() {
        new Select(visible(SORT_SELECT)).selectByValue("price,asc");
        return waitUntilOrdered(this::readPrices, Comparator.naturalOrder());
    }

    /** Selects Name (Z - A) and waits until the grid is ordered by name descending. */
    public HomePage sortByNameZToA() {
        new Select(visible(SORT_SELECT)).selectByValue("name,desc");
        return waitUntilOrdered(this::readNames, Comparator.reverseOrder());
    }

    /**
     * The Angular grid re-renders while it is being read, so a stale element
     * reference is treated as "not ready yet" and the read is polled again.
     */
    private <T> List<T> readUntilStable(Supplier<List<T>> reader) {
        return wait.until(driver -> {
            try {
                return reader.get();
            } catch (StaleElementReferenceException reRendering) {
                return null;
            }
        });
    }

    /** Waits until the grid values are ordered by the given comparator. */
    private <T> HomePage waitUntilOrdered(Supplier<List<T>> reader, Comparator<T> order) {
        waitUntil(driver -> {
            try {
                List<T> values = reader.get();
                if (values.size() < 2) {
                    return false;
                }
                List<T> sorted = new ArrayList<>(values);
                sorted.sort(order);
                return values.equals(sorted);
            } catch (StaleElementReferenceException reRendering) {
                return false;
            }
        });
        return this;
    }

    private List<String> readNames() {
        return driver.findElements(PRODUCT_NAMES).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .toList();
    }

    private List<Double> readPrices() {
        return driver.findElements(PRODUCT_PRICES).stream()
                .map(WebElement::getText)
                .map(BasePage::parsePrice)
                .toList();
    }
}
