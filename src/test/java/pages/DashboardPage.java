package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    WebDriver driver;

    // Locator
    By dashboardHeading = By.xpath("//h6[text()='Dashboard']");
    By userDropdown = By.className("oxd-userdropdown-tab");
    By logoutButton = By.xpath("//a[text()='Logout']");

    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Validate Dashboard
    public boolean isDashboardDisplayed() {
        return driver.findElement(dashboardHeading).isDisplayed();
    }

    public void clickUserDropdown() {
        driver.findElement(userDropdown).click();
    }

    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }
}
