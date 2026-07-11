package com.saucedemo.pages;

import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class CheckoutCompletePage extends BasePage {

    // ==================================
    // Locators
    // ==================================
    private final By pageTitle        = By.className("title");
    private final By completeHeader   = By.className("complete-header");
    private final By completeText     = By.className("complete-text");
    private final By ponyExpressImage = By.className("pony_express");
    private final By backHomeButton   = By.id("back-to-products");

    // ==================================
    // Constructor
    // ==================================
    public CheckoutCompletePage() {
        super();
    }

    // ==================================
    // Verification
    // ==================================
    public boolean isCheckoutCompletePageDisplayed() {
        ReportLogger.info("Verifying Checkout Complete page is displayed");
        boolean displayed = isDisplayed(pageTitle)
                && getPageTitle().equalsIgnoreCase("Checkout: Complete!");
        if (displayed) {
            ReportLogger.pass("Checkout Complete page displayed successfully");
        }
        return displayed;
    }

    public String getPageTitle() {
        ReportLogger.info("Fetching Checkout Complete page title");
        return getText(pageTitle);
    }

    public String getCompleteHeader() {
        ReportLogger.info("Fetching order completion header");
        return getText(completeHeader);
    }

    public String getCompleteMessage() {
        ReportLogger.info("Fetching order completion message");
        return getText(completeText);
    }

    public boolean isPonyExpressImageDisplayed() {
        ReportLogger.info("Checking if Pony Express image is displayed");
        boolean displayed = isDisplayed(ponyExpressImage);
        if (displayed) {
            ReportLogger.pass("Pony Express image displayed successfully");
        }
        return displayed;
    }

    // ==================================
    // Navigation
    // ==================================
    public ProductsPage clickBackHome() {
        ReportLogger.info("Clicking Back Home button");
        click(backHomeButton);
        ReportLogger.pass("Navigated back to Products page");
        return new ProductsPage();
    }
}
