package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Map;

import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.constants.AutomationIds;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class CartTests extends BaseTest {

    @Test(dataProvider = "testData",
            description = "Verify products are displayed in cart")
    @AutomationId(AutomationIds.VERIFY_CART)
    public void verifyProductsInCart(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage = loginPage.login(
                data.get("Username"),
                data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart page should be displayed.");

        assertTrue(
                cartPage.isProductDisplayed(data.get("Product Name")),
                "Product should be present in cart.");

        assertEquals(
                cartPage.getCartItemCount(),
               (int) Double.parseDouble(data.get("Expected Count")));
    }

    @Test(dataProvider = "testData",
            description = "Verify product can be removed from cart")
    @AutomationId(AutomationIds.REMOVE_CART_PRODUCT)
    public void verifyRemoveProduct(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage = loginPage.login(
                data.get("Username"),
                data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        cartPage.removeProduct(data.get("Product Name"));

        assertEquals(
                cartPage.getCartItemCount(),
                0,
                "Cart should be empty.");
    }

    @Test(dataProvider = "testData",
            description = "Verify Continue Shopping navigation")
    @AutomationId(AutomationIds.CONTINUE_SHOPPING)
    public void verifyContinueShopping(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage = loginPage.login(
                data.get("Username"),
                data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        ProductsPage inventoryPage =
                cartPage.continueShopping();

        assertTrue(
                inventoryPage.isProductsPageDisplayed(),
                "Products page should be displayed.");
    }

    @Test(dataProvider = "testData",
            description = "Verify checkout navigation from cart")
    @AutomationId(AutomationIds.CHECKOUT)
    public void verifyCheckoutNavigation(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage = loginPage.login(
                data.get("Username"),
                data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        assertTrue(
                cartPage.clickCheckout()
                        .isCheckoutInformationPageDisplayed(),
                "Checkout Information page should be displayed.");
    }
}