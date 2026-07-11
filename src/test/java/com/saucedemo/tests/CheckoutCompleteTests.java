package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Map;

import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.constants.AutomationIds;
import com.saucedemo.framework.constants.PromtMessages;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutInformationPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class CheckoutCompleteTests extends BaseTest {

    @Test(dataProvider = "testData",
            description = "Verify successful order completion")
    @AutomationId(AutomationIds.ORDER_COMPLETED)
    public void verifyOrderCompletion(Map<String, String> data) throws InterruptedException {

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

        assertEquals(
                completePage.getCompleteHeader(),
                PromtMessages.CompleteHeader);

        assertEquals(
                completePage.getCompleteMessage(),
                PromtMessages.CompleteMessage);
    }

    @Test(dataProvider = "testData",
            description = "Verify Back Home navigation")
    @AutomationId(AutomationIds.BACK_HOME)
    public void verifyBackHomeNavigation(Map<String, String> data) {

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

        ProductsPage inventoryPage =
                completePage.clickBackHome();

        assertTrue(
                inventoryPage.isProductsPageDisplayed());
    }

}