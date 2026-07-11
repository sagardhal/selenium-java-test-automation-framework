package com.saucedemo.pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.By;
import com.saucedemo.base.BasePage;
import com.saucedemo.reporting.ReportLogger;

public class ProductsPage extends BasePage {

    // ========================
    // Locators
    // ========================
    private final By pageTitle          = By.className("title");
    private final By productNames       = By.className("inventory_item_name");
    private final By productPrices      = By.className("inventory_item_price");
    private final By shoppingCartIcon   = By.className("shopping_cart_link");
    private final By shoppingCartBadge  = By.className("shopping_cart_badge");
    private final By sortDropdown       = By.className("product_sort_container");
    private final By menuButton         = By.id("react-burger-menu-btn");

    // ========================
    // Constructor
    // ========================
    public ProductsPage() {
        super();
    }

    // ========================
    // Verification
    // ========================
    public boolean isProductsPageDisplayed() {
        ReportLogger.info("Verifying Products page is displayed");
        boolean displayed = isDisplayed(pageTitle);
        if (displayed) {
            ReportLogger.pass("Products page displayed successfully");
        }
        return displayed;
    }

    public String getPageTitleText() {
        ReportLogger.info("Fetching Products page title");
        return getText(pageTitle);
    }

    public int getProductCount() {
        ReportLogger.info("Fetching product count on Products page");
        return getElements(productNames).size();
    }

    // ========================
    // Product Actions
    // ========================
    public void openProduct(String productName) {
        ReportLogger.info("Opening product details: " + productName);
        click(getProductNameLocator(productName));
        ReportLogger.pass("Product opened successfully: " + productName);
    }

    public void addProductToCart(String productName) {
        ReportLogger.info("Adding product to cart: " + productName);
        click(getAddToCartButton(productName));
        ReportLogger.pass("Product added to cart: " + productName);
    }

    public void removeProductFromCart(String productName) {
        ReportLogger.info("Removing product from cart: " + productName);
        click(getRemoveButton(productName));
        ReportLogger.pass("Product removed from cart: " + productName);
    }

    public boolean isProductDisplayed(String productName) {
        ReportLogger.info("Checking if product is displayed: " + productName);
        return isDisplayed(getProductNameLocator(productName));
    }

    public String getProductPrice(String productName) {
        ReportLogger.info("Fetching price for product: " + productName);
        By locator = By.xpath("//div[text()='" + productName
                + "']/ancestor::div[@class='inventory_item']"
                + "//div[@class='inventory_item_price']");
        return getText(locator);
    }

    // ========================
    // Product Lists
    // ========================
    public List<String> getProductNames() {
        ReportLogger.info("Fetching all product names");
        return getElementsText(productNames);
    }

    public List<String> getProductPrices() {
        ReportLogger.info("Fetching all product prices");
        return getElementsText(productPrices);
    }

    // ========================
    // Sorting
    // ========================
    public void sortProducts(String option) {
        ReportLogger.info("Sorting products by option: " + option);
        selectByVisibleText(sortDropdown, option);
        ReportLogger.pass("Products sorted successfully by: " + option);
    }

    public boolean verifySorting(List<String> actualList, String sortOption) {
        ReportLogger.info("Verifying product sorting for option: " + sortOption);
        List<String> expected = new ArrayList<>(actualList);

        switch (sortOption) {
            case "Name (A to Z)":
                Collections.sort(expected);
                break;
            case "Name (Z to A)":
                Collections.sort(expected, Collections.reverseOrder());
                break;
            default:
                return true;
        }

        boolean sortedCorrectly = actualList.equals(expected);
        if (sortedCorrectly) {
            ReportLogger.pass("Products sorted correctly for option: " + sortOption);
        } else {
            ReportLogger.warning("Products not sorted correctly for option: " + sortOption);
        }
        return sortedCorrectly;
    }

    // ========================
    // Cart
    // ========================
    public CartPage openCart() {
        ReportLogger.info("Opening shopping cart");
        click(shoppingCartIcon);
        ReportLogger.pass("Navigated to Cart page");
        return new CartPage();
    }

    public int getCartBadgeCount() {
        ReportLogger.info("Fetching cart badge count");
        if (!isElementPresent(shoppingCartBadge)) {
            ReportLogger.info("No items in cart badge");
            return 0;
        }
        int count = Integer.parseInt(getText(shoppingCartBadge));
        ReportLogger.info("Cart badge count: " + count);
        return count;
    }

    // ========================
    // Side Menu
    // ========================
    public SideMenuPage openSideMenu() {
        ReportLogger.info("Opening side menu");
        click(menuButton);
        ReportLogger.pass("Side menu opened successfully");
        return new SideMenuPage();
    }

    // ========================
    // Dynamic Locators
    // ========================
    private By getProductNameLocator(String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
    }

    private By getAddToCartButton(String productName) {
        return By.xpath("//div[text()='" + productName
                + "']/ancestor::div[@class='inventory_item']"
                + "//button[contains(text(),'Add to cart')]");
    }

    private By getRemoveButton(String productName) {
        return By.xpath("//div[text()='" + productName
                + "']/ancestor::div[@class='inventory_item']"
                + "//button[contains(text(),'Remove')]");
    }
}
