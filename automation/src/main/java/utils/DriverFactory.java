package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Creates and closes the browser session (headless Chrome by default,
 * -Dheadless=false to watch the browser). Selenium Manager resolves the
 * driver binary automatically.
 */
public final class DriverFactory {

    private static WebDriver driver;

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        if (ConfigReader.getBoolean("headless", true)) {
            options.addArguments("--headless=new");
        }
        // incognito = a clean cart and login state for every test method
        options.addArguments("--incognito", "--window-size=1440,1000", "--disable-gpu",
                "--no-sandbox", "--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("pageLoadTimeoutSeconds", 40)));
        return driver;
    }

    /** The current browser session, or null when no test is running. */
    public static WebDriver getDriver() {
        return driver;
    }

    public static void quit() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }
}
