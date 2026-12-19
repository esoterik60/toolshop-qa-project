package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.HomePage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

/**
 * Driver lifecycle for every test: a fresh incognito session before the method,
 * closed afterwards. URL and accounts come from config.properties.
 */
public abstract class BaseTest {

    protected static final String BASE_URL = ConfigReader.get("baseUrl", "https://practicesoftwaretesting.com");
    protected static final String CUSTOMER_EMAIL = ConfigReader.get("customerEmail", "customer@practicesoftwaretesting.com");
    protected static final String CUSTOMER_PASSWORD = ConfigReader.get("customerPassword", "welcome01");

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.createDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quit();
        driver = null;
    }

    protected HomePage openHomePage() {
        return new HomePage(driver).open(BASE_URL);
    }

    protected LoginPage openLoginPage() {
        return new LoginPage(driver).open(BASE_URL);
    }

    /** Logs in through the UI and lands on the product overview as a signed-in user. */
    protected HomePage loginAsCustomer() {
        openLoginPage().loginAs(CUSTOMER_EMAIL, CUSTOMER_PASSWORD);
        return new HomePage(driver).open(BASE_URL);
    }
}
