package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Product detail page (/product/{id}).
 */
public class ProductPage extends BasePage {

    private static final By NAME = By.cssSelector("[data-test='product-name']");
    private static final By UNIT_PRICE = By.cssSelector("[data-test='unit-price']");
    private static final By QUANTITY = By.cssSelector("[data-test='quantity']");
    private static final By ADD_TO_CART = By.cssSelector("[data-test='add-to-cart']");
    private static final By ADDED_TOAST = By.xpath("//*[contains(normalize-space(text()),'Product added to shopping cart')]");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage waitUntilLoaded() {
        visible(ADD_TO_CART);
        return this;
    }

    public String name() {
        return text(NAME);
    }

    public double unitPrice() {
        return parsePrice(text(UNIT_PRICE));
    }

    public ProductPage setQuantity(int quantity) {
        type(QUANTITY, String.valueOf(quantity));
        return this;
    }

    /** Clicks Add to cart and waits for the confirmation toast, so the cart is saved before the next page. */
    public ProductPage addToCart() {
        click(ADD_TO_CART);
        visible(ADDED_TOAST);
        return this;
    }
}
