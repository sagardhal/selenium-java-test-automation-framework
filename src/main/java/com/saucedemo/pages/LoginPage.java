package com.saucedemo.pages;

import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class LoginPage extends BasePage {

    //=========================================
    // Locators
    //=========================================
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage  = By.cssSelector("h3[data-test='error']");
    private final By pageTitle     = By.className("login_logo");

    //=========================================
    // Constructor
    //=========================================
    public LoginPage() {
        super();
    }

    //=========================================
    // Verification Methods
    //=========================================
    public boolean isLoginPageDisplayed() {
        ReportLogger.info("Verifying login page is displayed");
        return isDisplayed(pageTitle);
    }

    public String getErrorMessage() {
        ReportLogger.info("Fetching error message from login page");
        return getText(errorMessage);
    } 

    //=========================================
    // Login Methods
    //=========================================
    public ProductsPage login(String username, String password) {
        ReportLogger.info("Attempting login with username: " + username);

        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);

        ReportLogger.pass("Login button clicked successfully");
        return new ProductsPage();
    }

    public LoginPage loginWithInvalidCredentials(String username, String password) {
        ReportLogger.info("Attempting login with invalid credentials: " + username);

        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);

        ReportLogger.pass("Login attempt failed as expected");
        return this;
    }

    public LoginPage enterUsername(String username) {
        ReportLogger.info("Entering username: " + username);
        type(usernameField, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        ReportLogger.info("Entering password");
        type(passwordField, password);
        return this;
    }

    public LoginPage clickLoginButton() {
        ReportLogger.info("Clicking login button");
        click(loginButton);
        ReportLogger.pass("Login button clicked successfully");
        return this;
    }
}
