package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * Checkout wizard, steps 2-4 on /checkout: sign in, billing address and payment.
 * All steps share one URL, so the page object waits on the controls of each step.
 */
public class CheckoutPage extends BasePage {

    // Step 2 - sign in
    private static final By PROCEED_FROM_SIGN_IN = By.cssSelector("[data-test='proceed-2']");
    private static final By ALREADY_SIGNED_IN = By.xpath("//*[contains(text(),'already logged in')]");

    // Step 3 - billing address
    private static final By COUNTRY = By.cssSelector("[data-test='country']");
    private static final By POSTAL_CODE = By.cssSelector("[data-test='postal_code']");
    private static final By HOUSE_NUMBER = By.cssSelector("[data-test='house_number']");
    private static final By STREET = By.cssSelector("[data-test='street']");
    private static final By CITY = By.cssSelector("[data-test='city']");
    private static final By STATE = By.cssSelector("[data-test='state']");
    private static final By PROCEED_TO_PAYMENT = By.cssSelector("[data-test='proceed-3']");

    // Step 4 - payment
    private static final By PAYMENT_METHOD = By.cssSelector("[data-test='payment-method']");
    private static final By FINISH = By.cssSelector("[data-test='finish']");
    private static final By PAYMENT_SUCCESS = By.cssSelector("[data-test='payment-success-message']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage waitUntilSignInStepLoaded() {
        clickable(PROCEED_FROM_SIGN_IN);
        return this;
    }

    /** Step 2: text shown to a customer who is already signed in. */
    public String alreadySignedInMessage() {
        return text(ALREADY_SIGNED_IN);
    }

    /** Step 2 -> step 3. */
    public CheckoutPage proceedToAddress() {
        click(PROCEED_FROM_SIGN_IN);
        visible(COUNTRY);
        return this;
    }

    public CheckoutPage fillAddress(String countryValue, String postalCode, String houseNumber,
                                    String street, String city, String state) {
        new Select(visible(COUNTRY)).selectByValue(countryValue);
        type(POSTAL_CODE, postalCode);
        type(HOUSE_NUMBER, houseNumber);
        type(STREET, street);
        type(CITY, city);
        type(STATE, state);
        return this;
    }

    /** The "Proceed to checkout" button is disabled while a required field is empty. */
    public boolean isAddressFormValid() {
        return visible(PROCEED_TO_PAYMENT).isEnabled();
    }

    public CheckoutPage waitUntilAddressFormValid() {
        waitUntil(driver -> driver.findElement(PROCEED_TO_PAYMENT).isEnabled());
        return this;
    }

    /** Step 3 -> step 4. */
    public CheckoutPage proceedToPayment() {
        click(PROCEED_TO_PAYMENT);
        visible(PAYMENT_METHOD);
        return this;
    }

    /** Selects a payment method by value, for example "cash-on-delivery" or "credit-card". */
    public CheckoutPage selectPaymentMethod(String methodValue) {
        new Select(visible(PAYMENT_METHOD)).selectByValue(methodValue);
        return this;
    }

    /**
     * Clicks "Check payment" and waits for the payment result message.
     * The order is not confirmed here (no click on "Confirm"), so the demo data stays clean.
     */
    public CheckoutPage clickFinish() {
        click(FINISH);
        visible(PAYMENT_SUCCESS);
        return this;
    }

    public String paymentResultMessage() {
        return text(PAYMENT_SUCCESS);
    }
}
