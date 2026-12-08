package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage {
    WebDriver driver;

    // Locators
    By addButton = By.xpath("//button[normalize-space()='Add']");
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By middleName = By.xpath("//input[@placeholder='Middle Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By submitButton = By.xpath("//button[@type='submit']");
    By personalDetails = By.xpath("//h6[text()='Personal Details']");

    // Constructor
    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    // Click Add button
    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    // Enter employee details
    public void enterEmployeeDetails(String first, String middle, String last) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(middleName).sendKeys(middle);
        driver.findElement(lastName).sendKeys(last);
    }

    // Submit employee details
    public void submitEmployeeDetails() throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(submitButton).click();
    }

    // Validate Personal Details page
    public boolean isPersonalDetailsDisplayed() {
        return driver.findElement(personalDetails).isDisplayed();
    }
}
