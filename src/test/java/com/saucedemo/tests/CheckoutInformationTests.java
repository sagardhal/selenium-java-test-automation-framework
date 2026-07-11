package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Map;

import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.constants.AutomationIds;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutInformationPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class CheckoutInformationTests extends BaseTest {

    @Test(dataProvider = "testData",
            description = "Verify user can proceed to Checkout Overview with valid information")
    @AutomationId(AutomationIds.CHECKOUT_INFORMATION)
    public void verifyCheckoutInformation(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage =
                loginPage.login(
                        data.get("Username"),
                        data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        CheckoutInformationPage informationPage =
                cartPage.clickCheckout();

        CheckoutOverviewPage overviewPage =
                informationPage.continueCheckout(
                        data.get("First Name"),
                        data.get("Last Name"),
                        data.get("Postal Code"));

        assertTrue(
                overviewPage.isCheckoutOverviewPageDisplayed(),
                "Checkout Overview page should be displayed.");
    }

    @Test(dataProvider = "testData",
            description = "Verify mandatory field validations")
    @AutomationId(AutomationIds.CHECKOUT_INFORMATION_VALIDATION)
    public void verifyMandatoryFieldValidation(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage =
                loginPage.login(
                        data.get("Username"),
                        data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        CheckoutInformationPage informationPage =
                cartPage.clickCheckout();

        informationPage.enterCheckoutInformation(
                data.get("First Name"),
                data.get("Last Name"),
                data.get("Postal Code"));

        informationPage.clickContinue();

        assertEquals(
                informationPage.getErrorMessage(),
                data.get("Expected Result"),
                "Validation message mismatch.");
    }
}