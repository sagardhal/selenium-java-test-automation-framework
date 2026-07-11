package com.saucedemo.pages;

import java.util.List;
import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class CheckoutOverviewPage extends BasePage {

    // ==================================
    // Locators
    // ==================================
    private final By pageTitle           = By.className("title");
    private final By cartItems           = By.className("cart_item");
    private final By productNames        = By.className("inventory_item_name");
    private final By productPrices       = By.className("inventory_item_price");
    private final By paymentInformation  = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingInformation = By.cssSelector("[data-test='shipping-info-value']");
    private final By itemTotal           = By.cssSelector("[data-test='subtotal-label']");
    private final By tax                 = By.cssSelector("[data-test='tax-label']");
    private final By total               = By.cssSelector("[data-test='total-label']");
    private final By finishButton        = By.id("finish");
    private final By cancelButton        = By.id("cancel");

    // ==================================
    // Constructor
    // ==================================
    public CheckoutOverviewPage() {
        super();
    }

    // ==================================
    // Verification
    // ==================================
    public boolean isCheckoutOverviewPageDisplayed() {
        ReportLogger.info("Verifying Checkout Overview page is displayed");
        boolean displayed = isDisplayed(pageTitle)
                && getPageTitle().equalsIgnoreCase("Checkout: Overview");
        if (displayed) {
            ReportLogger.pass("Checkout Overview page displayed successfully");
        }
        return displayed;
    }

    public String getPageTitle() {
        ReportLogger.info("Fetching Checkout Overview page title");
        return getText(pageTitle);
    }

    // ==================================
    // Product Details
    // ==================================
    public int getProductCount() {
        ReportLogger.info("Fetching product count in checkout overview");
        return getElements(cartItems).size();
    }

    public List<String> getProductNames() {
        ReportLogger.info("Fetching product names in checkout overview");
        return getElementsText(productNames);
    }

    public List<String> getProductPrices() {
        ReportLogger.info("Fetching product prices in checkout overview");
        return getElementsText(productPrices);
    }

    public boolean isProductDisplayed(String productName) {
        ReportLogger.info("Checking if product is displayed: " + productName);
        return isDisplayed(getProductLocator(productName));
    }

    // ==================================
    // Summary Information
    // ==================================
    public String getPaymentInformation() {
        ReportLogger.info("Fetching payment information");
        return getText(paymentInformation);
    }

    public String getShippingInformation() {
        ReportLogger.info("Fetching shipping information");
        return getText(shippingInformation);
    }

    public String getItemTotal() {
        ReportLogger.info("Fetching item total");
        return getText(itemTotal);
    }

    public String getTax() {
        ReportLogger.info("Fetching tax amount");
        return getText(tax);
    }

    public String getTotal() {
        ReportLogger.info("Fetching total amount");
        return getText(total);
    }

    // ==================================
    // Navigation
    // ==================================
    public CheckoutCompletePage clickFinish() {
        ReportLogger.info("Clicking Finish button");
        click(finishButton);
        ReportLogger.pass("Navigated to Checkout Complete page");
        return new CheckoutCompletePage();
    }

    public ProductsPage clickCancel() {
        ReportLogger.info("Clicking Cancel button");
        click(cancelButton);
        ReportLogger.pass("Navigated back to Products page");
        return new ProductsPage();
    }

    // ==================================
    // Dynamic Locators
    // ==================================
    private By getProductLocator(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
    }
}
