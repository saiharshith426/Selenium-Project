package tests;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

import base.BaseTest;

public class ValidateElementsTest extends BaseTest {
    @Test
    public void validateElementsTest() throws InterruptedException {
        Thread.sleep(2000);

        // Validate username field
        WebElement username = driver.findElement(By.name("username"));
        assertTrue(username.isDisplayed());
        assertTrue(username.isEnabled());

        // Validate password field
        WebElement password = driver.findElement(By.name("password"));
        assertTrue(password.isDisplayed());
        assertTrue(password.isEnabled());

        // Validate login button
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        assertTrue(loginButton.isDisplayed());
        assertTrue(loginButton.isEnabled());
        System.out.println("All web elements validated successfully");
    }

    @Test
    public void validateDashboardTest() throws InterruptedException {
        // Enter username
        driver.findElement(By.name("username")).sendKeys("Admin");
        // Enter password
        driver.findElement(By.name("password")).sendKeys("admin123");
        // Click login button
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);

        // Validate dashboard heading
        WebElement dashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        assertTrue(dashboard.isDisplayed());
        System.out.println("Dashboard element validated successfully");
    }

    @Test
    public void validateCheckboxTest() throws InterruptedException {
        // Enter username
        driver.findElement(By.name("username")).sendKeys("Admin");
        // Enter password
        driver.findElement(By.name("password")).sendKeys("admin123");
        // Click login button
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();

        // Locate first employee checkbox
        WebElement checkbox = driver.findElement(By.xpath("//div[@class='oxd-table-body']//input[@type='checkbox']"));

        // Validate checkbox is initially unchecked
        assertTrue(!checkbox.isSelected());

        // Click checkbox
        Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]/div[1]/div/div[1]/div/div/label/span")).click();

        // Validate checkbox is selected
        assertTrue(checkbox.isSelected());
        Thread.sleep(3000);
        System.out.println("Checkbox validated successfully");
    }
}
