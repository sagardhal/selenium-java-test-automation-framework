package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Map;

import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.constants.AutomationIds;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutInformationPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class CheckoutOverviewTests extends BaseTest {

    @Test(dataProvider = "testData",
            description = "Verify checkout overview details")
    @AutomationId(AutomationIds.CHECKOUT_OVERVIEW)
    public void verifyOrderSummary(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage = 
                loginPage.login(
                        data.get("Username"),
                        data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        CheckoutInformationPage infoPage =
                cartPage.clickCheckout();

        CheckoutOverviewPage overviewPage =
                infoPage.continueCheckout(
                        data.get("First Name"),
                        data.get("Last Name"),
                        data.get("Postal Code"));

        assertTrue(
                overviewPage.isCheckoutOverviewPageDisplayed());

        assertTrue(
                overviewPage.isProductDisplayed(
                        data.get("Product Name")));

        assertEquals(
                overviewPage.getProductCount(),
                Integer.parseInt("1"));
    }

    @Test(dataProvider = "testData",
            description = "Verify Finish Order")
    @AutomationId(AutomationIds.FINISH_ORDER)
    public void verifyFinishOrder(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage =
                loginPage.login(
                        data.get("Username"),
                        data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        CartPage cartPage = productsPage.openCart();

        CheckoutInformationPage infoPage =
                cartPage.clickCheckout();

        CheckoutOverviewPage overviewPage =
                infoPage.continueCheckout(
                        data.get("First Name"),
                        data.get("Last Name"),
                        data.get("Postal Code"));

        CheckoutCompletePage completePage =
                overviewPage.clickFinish();

        assertTrue(
                completePage.isCheckoutCompletePageDisplayed());
    }

}