package tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import base.BaseTest;

import static org.junit.Assert.assertTrue;

public class WaitTest extends BaseTest {
    @Test
    public void explicitWaitTest() throws InterruptedException {
        // Create explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for username field
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        username.sendKeys("Admin");

        // Wait for password field
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );
        password.sendKeys("admin123");

        // Wait for login button
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))
        );
        loginButton.click();

        // Wait for Dashboard to appear
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[text()='Dashboard']")
                )
        );

        // Wait for PIM module
        WebElement pim = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[normalize-space()='PIM']")
                )
        );
        pim.click();

        // Wait for Employee Name field
        WebElement employeeName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//input[@placeholder='Type for hints...'])[1]")
                )
        );
        employeeName.sendKeys("Sai");

        // Wait for employee suggestion
        WebElement suggestion = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@role='option']")
                )
        );

        // Validate suggestion is displayed
        assertTrue(suggestion.isDisplayed());

        // Click employee suggestion
        suggestion.click();
        System.out.println("Explicit wait test passed successfully");
    }
}