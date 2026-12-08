package utils;

import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.WebDriver;

public class ScreenshotRule extends TestWatcher {
    private WebDriver driver;

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    @Override
    protected void failed(Throwable e, Description description) {
        if (driver != null) {
            String testName = description.getMethodName();
            ScreenshotUtil.captureScreenshot(driver, testName);
            System.out.println("Screenshot captured for failed test: " + testName);
        }
    }

    @Override
    protected void finished(Description description) {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}