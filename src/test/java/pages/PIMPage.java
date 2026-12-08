package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {
    WebDriver driver;

    // Locators
    By pimModule = By.xpath("//span[normalize-space()='PIM']");
    By pimHeading = By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']");

    // Constructor
    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click PIM module
    public void clickPIM() {
        driver.findElement(pimModule).click();
    }

    // Validate PIM page
    public boolean isPIMDisplayed() {
        return driver.findElement(pimHeading).isDisplayed();
    }
}
