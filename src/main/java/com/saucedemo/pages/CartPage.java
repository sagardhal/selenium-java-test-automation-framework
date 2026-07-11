package com.saucedemo.pages;

import java.util.List;
import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class CartPage extends BasePage {

    // ==================================
    // Locators
    // ==================================
    private final By pageTitle           = By.className("title");
    private final By cartItems           = By.className("cart_item");
    private final By productNames        = By.className("inventory_item_name");
    private final By productPrices       = By.className("inventory_item_price");
    private final By quantity            = By.className("cart_quantity");
    private final By continueShoppingBtn = By.id("continue-shopping");
    private final By checkoutBtn         = By.id("checkout");

    // ==================================
    // Constructor
    // ==================================
    public CartPage() {
        super();
    }

    // ==================================
    // Verification
    // ==================================
    public boolean isCartPageDisplayed() {
        ReportLogger.info("Verifying Cart page is displayed");
        boolean displayed = isDisplayed(pageTitle)
                && getPageTitleText().equalsIgnoreCase("Your Cart");
        if (displayed) {
            ReportLogger.pass("Cart page displayed successfully");
        }
        return displayed;
    }

    public String getPageTitleText() {
        ReportLogger.info("Fetching Cart page title");
        return getText(pageTitle);
    }

    public int getCartItemCount() {
        ReportLogger.info("Fetching cart item count");
        return getElements(cartItems).size();
    }

    // ==================================
    // Product Details
    // ==================================
    public boolean isProductDisplayed(String productName) {
        ReportLogger.info("Checking if product is displayed: " + productName);
        return isDisplayed(getProductLocator(productName));
    }

    public String getProductPrice(String productName) {
        ReportLogger.info("Fetching price for product: " + productName);
        return getText(getProductPriceLocator(productName));
    }

    public String getProductQuantity(String productName) {
        ReportLogger.info("Fetching quantity for product: " + productName);
        return getText(getQuantityLocator(productName));
    }

    public List<String> getProductNames() {
        ReportLogger.info("Fetching all product names in cart");
        return getElementsText(productNames);
    }

    public List<String> getProductPrices() {
        ReportLogger.info("Fetching all product prices in cart");
        return getElementsText(productPrices);
    }

    // ==================================
    // Actions
    // ==================================
    public void removeProduct(String productName) {
        ReportLogger.info("Removing product: " + productName);
        click(getRemoveButton(productName));
        ReportLogger.pass("Product removed successfully: " + productName);
    }

    public ProductsPage continueShopping() {
        ReportLogger.info("Clicking Continue Shopping button");
        click(continueShoppingBtn);
        ReportLogger.pass("Navigated back to Products page");
        return new ProductsPage();
    }

    public CheckoutInformationPage clickCheckout() {
        ReportLogger.info("Clicking Checkout button");
        click(checkoutBtn);
        ReportLogger.pass("Navigated to Checkout Information page");
        return new CheckoutInformationPage();
    }

    // ==================================
    // Dynamic Locators
    // ==================================
    private By getProductLocator(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
    }

    private By getProductPriceLocator(String productName) {
        return By.xpath("//div[text()='" + productName + "']"
                + "/ancestor::div[@class='cart_item']"
                + "//div[@class='inventory_item_price']");
    }

    private By getQuantityLocator(String productName) {
        return By.xpath("//div[text()='" + productName + "']"
                + "/ancestor::div[@class='cart_item']"
                + "//div[@class='cart_quantity']");
    }

    private By getRemoveButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']"
                + "/ancestor::div[@class='cart_item']"
                + "//button[contains(text(),'Remove')]");
    }
}
