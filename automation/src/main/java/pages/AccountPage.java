package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * My account page (/account), shown after a successful login.
 */
public class AccountPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector("[data-test='page-title']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public String pageTitle() {
        return text(PAGE_TITLE);
    }
}
