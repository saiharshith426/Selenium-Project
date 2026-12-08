package tests;

import base.BaseTest;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class NavigationTest extends BaseTest {
    @Test
    public void navigationTest() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Validate Dashboard
        DashboardPage dashboardPage = new DashboardPage(driver);
        assertTrue(dashboardPage.isDashboardDisplayed());

        // Click PIM module
        PIMPage pimPage = new PIMPage(driver);
        pimPage.clickPIM();

        // Validate PIM page
        assertTrue(pimPage.isPIMDisplayed());
    }
}
