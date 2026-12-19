package listeners;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.DriverFactory;

/**
 * Saves a screenshot to target/screenshots/ when a test fails, so the failure
 * report has the state of the browser at the moment of the failure.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        if (!(driver instanceof TakesScreenshot screenshots)) {
            return;
        }
        try {
            Path folder = Paths.get("target", "screenshots");
            Files.createDirectories(folder);
            String testName = result.getTestClass().getName() + "." + result.getName();
            String fileName = testName + "_" + System.currentTimeMillis() + ".png";
            Files.write(folder.resolve(fileName), screenshots.getScreenshotAs(OutputType.BYTES));
            System.out.println("Failure screenshot saved: " + folder.resolve(fileName));
        } catch (Exception e) {
            System.out.println("Could not save a failure screenshot: " + e.getMessage());
        }
    }
}
