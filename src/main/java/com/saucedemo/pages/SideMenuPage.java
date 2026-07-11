package com.saucedemo.pages;

import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class SideMenuPage extends BasePage {

    //=========================================
    // Locators
    //=========================================
    private final By allItemsLink      = By.id("inventory_sidebar_link");
    private final By aboutLink         = By.id("about_sidebar_link");
    private final By logoutLink        = By.id("logout_sidebar_link");
    private final By resetAppStateLink = By.id("reset_sidebar_link");
    private final By closeMenuButton   = By.id("react-burger-cross-btn");

    //=========================================
    // Constructor
    //=========================================
    public SideMenuPage() {
        super();
    }

    //=========================================
    // Verification Methods
    //=========================================
    public boolean isMenuDisplayed() {
        ReportLogger.info("Verifying side menu is displayed");
        boolean displayed = isDisplayed(closeMenuButton);
        if (displayed) {
            ReportLogger.pass("Side menu displayed successfully");
        }
        return displayed;
    }

    //=========================================
    // Navigation Methods
    //=========================================
    public ProductsPage clickAllItems() {
        ReportLogger.info("Clicking All Items link");
        click(allItemsLink);
        ReportLogger.pass("Navigated to Products page via All Items");
        return new ProductsPage();
    }

    public void clickAbout() {
        ReportLogger.info("Clicking About link");
        click(aboutLink);
        ReportLogger.pass("Navigated to About page");
    }

    public LoginPage logout() {
        ReportLogger.info("Clicking Logout link");
        click(logoutLink);
        ReportLogger.pass("Logged out successfully, navigated to Login page");
        return new LoginPage();
    }

    public SideMenuPage resetAppState() {
        ReportLogger.info("Clicking Reset App State link");
        click(resetAppStateLink);
        ReportLogger.pass("Application state reset successfully");
        return this;
    }

    public ProductsPage closeMenu() {
        ReportLogger.info("Clicking Close Menu button");
        click(closeMenuButton);
        ReportLogger.pass("Side menu closed successfully");
        return new ProductsPage();
    }
}