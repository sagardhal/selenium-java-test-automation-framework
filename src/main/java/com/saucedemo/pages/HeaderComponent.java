package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.saucedemo.reporting.ReportLogger;

public class HeaderComponent {
    private WebDriver driver;

    // Locators
    private By usernameField   = By.id("user-name");
    private By passwordField   = By.id("password");
    private By loginButton     = By.id("login-button");
    private By errorMessage    = By.cssSelector("h3[data-test='error']");
    private By inventoryPage   = By.id("inventory_container"); 

    // Constructor
    public HeaderComponent(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void login(String username, String password) {
        ReportLogger.info("Attempting login with username: " + username);

        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();

        ReportLogger.pass("Login button clicked successfully");
    }

    // Capture error message
    public String getErrorMessage() {
        ReportLogger.info("Fetching error message from HeaderComponent");
        String message = driver.findElement(errorMessage).getText();
        ReportLogger.warning("Error message displayed: " + message);
        return message;
    }

    // For positive scenarios
    public boolean isInventoryPageDisplayed() {
        ReportLogger.info("Checking if Inventory page is displayed");
        boolean displayed = driver.findElement(inventoryPage).isDisplayed();
        if (displayed) {
            ReportLogger.pass("Inventory page displayed successfully");
        }
        return displayed;
    }
}
