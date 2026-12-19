package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Login page (/auth/login).
 */
public class LoginPage extends BasePage {

    private static final By EMAIL = By.cssSelector("[data-test='email']");
    private static final By PASSWORD = By.cssSelector("[data-test='password']");
    private static final By SUBMIT = By.cssSelector("[data-test='login-submit']");
    private static final By ERROR = By.cssSelector("[data-test='login-error']");
    private static final By REGISTER_LINK = By.cssSelector("[data-test='register-link']");
    private static final By FORGOT_PASSWORD_LINK = By.cssSelector("[data-test='forgot-password-link']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "/auth/login");
        visible(EMAIL);
        return this;
    }

    /** Submits valid credentials and waits until the app leaves the login page. */
    public void loginAs(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(SUBMIT);
        waitUntil(driver -> !driver.getCurrentUrl().contains("/auth/login"));
    }

    /** Submits credentials that should be rejected and returns the visible error text. */
    public String submitInvalidLogin(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(SUBMIT);
        return text(ERROR);
    }

    public String passwordFieldType() {
        return visible(PASSWORD).getAttribute("type");
    }

    public boolean isRegisterLinkDisplayed() {
        return isPresent(REGISTER_LINK);
    }

    public boolean isForgotPasswordLinkDisplayed() {
        return isPresent(FORGOT_PASSWORD_LINK);
    }
}
