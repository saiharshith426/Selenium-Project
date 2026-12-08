package base;

import org.junit.Before;
import org.junit.Rule;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ScreenshotRule;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    @Rule
    public ScreenshotRule screenshotRule = new ScreenshotRule();

    @Before
    public void setup() {
        driver = new ChromeDriver();
        screenshotRule.setDriver(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
}
