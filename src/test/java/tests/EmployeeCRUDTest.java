package tests;

import base.BaseTest;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.PIMPage;
import pages.AddEmployeePage;
import pages.EmployeePage;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class EmployeeCRUDTest extends BaseTest {
    @Test
    public void readEmployeeTest() throws InterruptedException {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Click PIM module
        PIMPage pimPage = new PIMPage(driver);
        pimPage.clickPIM();

        // Create EmployeePage object
        EmployeePage employeePage = new EmployeePage(driver);

        // Search existing employee
        employeePage.searchEmployee("Sai Harshith Yadav");

        // Validate employee
        assertTrue(employeePage.isEmployeeDisplayed());
        System.out.println("Employee found successfully");
    }

    @Test
    public void updateEmployeeTest() throws InterruptedException {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Click PIM module
        PIMPage pimPage = new PIMPage(driver);
        pimPage.clickPIM();

        // Create employee
        AddEmployeePage addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.clickAdd();
        System.out.println(driver.getCurrentUrl());
        addEmployeePage.enterEmployeeDetails("Sai", "Update", "Yadav");
        addEmployeePage.submitEmployeeDetails();
        assertTrue(addEmployeePage.isPersonalDetailsDisplayed());
        System.out.println("Employee added successfully");

        // Click PIM module again
        pimPage.clickPIM();

        // Create EmployeePage object
        EmployeePage employeePage = new EmployeePage(driver);

        // Search employee
        employeePage.searchEmployee("Sai Update Yadav");

        // Click edit button
        employeePage.clickEdit();

        // Update last name
        employeePage.updateLastName("Kumar");

        // Validate updated last name
        assertTrue(employeePage.getUpdatedLastName().equals("Kumar"));
        System.out.println("Employee updated successfully");
    }

    @Test
    public void deleteEmployeeTest() throws InterruptedException {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Click PIM module
        PIMPage pimPage = new PIMPage(driver);
        pimPage.clickPIM();

        // Create employee
        AddEmployeePage addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.clickAdd();
        addEmployeePage.enterEmployeeDetails("Sai", "Delete", "Yadav");
        addEmployeePage.submitEmployeeDetails();
        assertTrue(addEmployeePage.isPersonalDetailsDisplayed());
        System.out.println("Employee added successfully");

        // Create EmployeePage object
        pimPage.clickPIM();
        EmployeePage employeePage = new EmployeePage(driver);

        // Search employee
        employeePage.searchEmployee("Sai Delete Yadav");

        // Delete employee
        employeePage.deleteEmployee();

        // Validate deletion
        assertTrue(employeePage.isSuccessMessageDisplayed());
        System.out.println("Employee deleted successfully");
    }
}
