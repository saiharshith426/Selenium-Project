package tests;

import base.BaseTest;
import org.junit.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;

import static org.junit.Assert.assertTrue;

public class LoginLogoutTest extends BaseTest {
    @Test
    public void loginTest() {
        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Perform login
        loginPage.login("Admin", "admin123");

        // Create DashboardPage object
        DashboardPage dashboardPage = new DashboardPage(driver);

        // Validate Dashboard
        assertTrue(dashboardPage.isDashboardDisplayed());

        // assertTrue(false);
        // Create PIMPage object
        PIMPage pimPage = new PIMPage(driver);

        // Click PIM module
        pimPage.clickPIM();

        // Validate PIM page
        assertTrue(pimPage.isPIMDisplayed());
    }

    @Test
    public void logoutTest() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Open user dropdown
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickUserDropdown();

        // Click logout
        dashboardPage.clickLogout();

        // Validate login page
        assertTrue(driver.getCurrentUrl().contains("/auth/login"));
        System.out.println("Logout successful");
    }
}
