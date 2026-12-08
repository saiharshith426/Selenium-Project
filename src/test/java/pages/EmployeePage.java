package pages;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class EmployeePage {
    WebDriver driver;

    // Locators
    By employeeName = By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input");
    By searchButton = By.xpath("//button[@type='submit']");
    By searchedEmployee = By.xpath("//div[contains(text(),'Sai')]");
    By editButton = By.xpath("//div[@class='oxd-table-card']//button[1]");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By updateLastName = By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[1]/div/div/div/div[2]/div[3]/div[2]/input");
    By deleteButton = By.xpath("//div[@class='oxd-table-card']//button[2]");
    By confirmDeleteButton = By.xpath("/html/body/div/div[3]/div/div/div/div[3]/button[2]");
    By successMessage = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");

    // Constructor
    public EmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    // Search employee
    public void searchEmployee(String name) throws InterruptedException {
        driver.findElement(employeeName).sendKeys(name);
        Thread.sleep(2000);
        driver.findElement(searchButton).click();
    }

    // Validate employee is displayed
    public boolean isEmployeeDisplayed() {
        return driver.findElement(searchedEmployee).isDisplayed();
    }

    // Click edit button
    public void clickEdit() {
        driver.findElement(editButton).click();
    }

    // Update last name
    public void updateLastName(String name) throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(lastName).sendKeys(Keys.CONTROL, "a");
        driver.findElement(lastName).sendKeys(name);
        driver.findElement(searchButton).click();
    }

    // Validate updated last name
    public String getUpdatedLastName() {
        return driver.findElement(updateLastName).getAttribute("value");
    }

    // Delete employee
    public void deleteEmployee() {
        driver.findElement(deleteButton).click();
        driver.findElement(confirmDeleteButton).click();
    }

    // Validate success message
    public boolean isSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }
}
