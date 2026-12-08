package tests;

import base.BaseTest;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class DynamicElementsTest extends BaseTest {
    @Test
    public void employeeSuggestionsTest() throws InterruptedException {
        // Enter username
        driver.findElement(By.name("username")).sendKeys("Admin");

        // Enter password
        driver.findElement(By.name("password")).sendKeys("admin123");

        // Click login button
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Click PIM module
        driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();

        // Enter employee name
        driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input"))
                .sendKeys("Sai");

        Thread.sleep(2000);

        // Locate employee suggestion
        WebElement suggestion = driver.findElement(By.xpath("//div[@role='option']"));

        // Validate suggestion is displayed
        assertTrue(suggestion.isDisplayed());

        // Click employee suggestion
        suggestion.click();
        System.out.println("Dynamic suggestion handled successfully");
    }
}
