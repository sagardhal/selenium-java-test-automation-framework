package com.saucedemo.pages;

import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class CheckoutInformationPage extends BasePage {

    // ==================================
    // Locators
    // ==================================
    private final By pageTitle     = By.className("title");
    private final By firstNameTxt  = By.id("first-name");
    private final By lastNameTxt   = By.id("last-name");
    private final By postalCodeTxt = By.id("postal-code");
    private final By continueBtn   = By.id("continue");
    private final By cancelBtn     = By.id("cancel");
    private final By errorMessage  = By.cssSelector("h3[data-test='error']");

    // ==================================
    // Constructor
    // ==================================
    public CheckoutInformationPage() {
        super();
    }

    // ==================================
    // Verification
    // ==================================
    public boolean isCheckoutInformationPageDisplayed() {
        ReportLogger.info("Verifying Checkout Information page is displayed");
        boolean displayed = isDisplayed(pageTitle)
                && getPageTitle().equalsIgnoreCase("Checkout: Your Information");
        if (displayed) {
            ReportLogger.pass("Checkout Information page displayed successfully");
        }
        return displayed;
    }

    public String getPageTitle() {
        ReportLogger.info("Fetching Checkout Information page title");
        return getText(pageTitle);
    }

    // ==================================
    // Enter Customer Information
    // ==================================
    public void enterFirstName(String firstName) {
        ReportLogger.info("Entering first name: " + firstName);
        type(firstNameTxt, firstName);
    }

    public void enterLastName(String lastName) {
        ReportLogger.info("Entering last name: " + lastName);
        type(lastNameTxt, lastName);
    }

    public void enterPostalCode(String postalCode) {
        ReportLogger.info("Entering postal code: " + postalCode);
        type(postalCodeTxt, postalCode);
    }

    public void enterCheckoutInformation(String firstName,
                                         String lastName,
                                         String postalCode) {
        ReportLogger.info("Entering checkout information: " 
                          + firstName + " " + lastName + ", " + postalCode);
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        ReportLogger.pass("Checkout information entered successfully");
    }

    // ==================================
    // Navigation
    // ==================================
    public CheckoutOverviewPage clickContinue() {
        ReportLogger.info("Clicking Continue button");
        click(continueBtn);
        ReportLogger.pass("Navigated to Checkout Overview page");
        return new CheckoutOverviewPage();
    }

    public ProductsPage clickCancel() {
        ReportLogger.info("Clicking Cancel button");
        click(cancelBtn);
        ReportLogger.pass("Navigated back to Products page");
        return new ProductsPage();
    }

    public CheckoutOverviewPage continueCheckout(String firstName,
                                                 String lastName,
                                                 String postalCode) {
        ReportLogger.info("Continuing checkout with provided information");
        enterCheckoutInformation(firstName, lastName, postalCode);
        click(continueBtn);
        ReportLogger.pass("Navigated to Checkout Overview page");
        return new CheckoutOverviewPage();
    }

    // ==================================
    // Validation
    // ==================================
    public String getErrorMessage() {
        ReportLogger.info("Fetching error message from Checkout Information page");
        return getText(errorMessage);
    }
}
