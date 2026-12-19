package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Checkout wizard, step 1 - cart review (/checkout).
 */
public class CartPage extends BasePage {

    private static final By PRODUCT_TITLES = By.cssSelector("[data-test='product-title']");
    private static final By PRODUCT_QUANTITIES = By.cssSelector("[data-test='product-quantity']");
    private static final By LINE_PRICES = By.cssSelector("[data-test='line-price']");
    private static final By CART_TOTAL = By.cssSelector("[data-test='cart-total']");
    private static final By CONTINUE_SHOPPING = By.cssSelector("[data-test='continue-shopping']");
    private static final By PROCEED_TO_CHECKOUT = By.cssSelector("[data-test='proceed-1']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open(String baseUrl) {
        driver.get(baseUrl + "/checkout");
        return waitUntilLoaded();
    }

    /** The cart step is ready when the "Proceed to checkout" button is enabled. */
    public CartPage waitUntilLoaded() {
        waitUntil(driver -> {
            List<WebElement> buttons = driver.findElements(PROCEED_TO_CHECKOUT);
            return !buttons.isEmpty() && buttons.get(0).isEnabled();
        });
        return this;
    }

    public List<String> productTitles() {
        return texts(PRODUCT_TITLES);
    }

    public int firstProductQuantity() {
        String value = driver.findElements(PRODUCT_QUANTITIES).get(0).getAttribute("value");
        return Integer.parseInt(value.trim());
    }

    public double firstLinePrice() {
        return parsePrice(text(LINE_PRICES));
    }

    public double cartTotal() {
        return parsePrice(text(CART_TOTAL));
    }

    public HomePage continueShopping() {
        click(CONTINUE_SHOPPING);
        waitUntil(driver -> driver.getCurrentUrl().endsWith("/"));
        return new HomePage(driver).waitUntilLoaded();
    }

    /** Step 1 -> step 2 (sign in / "already logged in" confirmation). */
    public CheckoutPage proceedToSignIn() {
        click(PROCEED_TO_CHECKOUT);
        return new CheckoutPage(driver).waitUntilSignInStepLoaded();
    }
}
