package tests;

import base.BaseTest;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.PIMPage;
import pages.AddEmployeePage;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class AddEmployeeTest extends BaseTest {
    @Test
    public void addEmployeeTest() throws InterruptedException {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Click PIM module
        PIMPage pimPage = new PIMPage(driver);
        pimPage.clickPIM();

        // Create AddEmployeePage object
        AddEmployeePage addEmployeePage = new AddEmployeePage(driver);

        // Click Add button
        addEmployeePage.clickAdd();

        // Enter employee details
        addEmployeePage.enterEmployeeDetails("Sai", "Harshith", "Yadav");

        // Submit employee details
        addEmployeePage.submitEmployeeDetails();

        // Validate Personal Details page
        assertTrue(addEmployeePage.isPersonalDetailsDisplayed());
        System.out.println("Employee Added Successfully");
    }
}
