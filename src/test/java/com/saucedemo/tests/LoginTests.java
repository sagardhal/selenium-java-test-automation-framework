package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Map;

import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.constants.AutomationIds;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class LoginTests extends BaseTest {

    @Test(
            dataProvider = "testData",
            description = "Verify successful login with valid credentials")
    @AutomationId(AutomationIds.LOGIN_POSITIVE)
    public void verifySuccessfulLogin(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();

        ProductsPage productsPage = loginPage.login(
                data.get("Username"),
                data.get("Password"));

        assertTrue(
                productsPage.isProductsPageDisplayed(),
                "Products page should be displayed after successful login.");
    }

    @Test(
            dataProvider = "testData",
            description = "Verify all invalid login scenarios")
    @AutomationId(AutomationIds.LOGIN_NEGATIVE)
    public void verifyInvalidLogin(Map<String, String> data) {


        LoginPage loginPage = new LoginPage();

        loginPage.loginWithInvalidCredentials(
                data.get("Username"),
                data.get("Password"));

        assertEquals(
                loginPage.getErrorMessage(),
                data.get("Expected Result"),
                "Incorrect error message displayed.");
    }

//    @Test(
//            dataProvider = "testData",
//            description = "Verify user logout")
//    @AutomationId("LOGOUT")
//    public void verifyLogout(Map<String, String> data) {
//
//        System.out.println("Executing : " + data.get("JIRA Test Case ID"));
//        System.out.println("Scenario  : " + data.get("Description"));
//
//        LoginPage loginPage = new LoginPage();
//
//        ProductsPage productsPage = loginPage.login(
//                data.get("Username"),
//                data.get("Password"));
//
//        SideMenuPage sideMenu = productsPage.openSideMenu();
//
//        sideMenu.clickLogout();
//
//        assertTrue(
//                loginPage.isLoginPageDisplayed(),
//                "Login page should be displayed after logout.");
//    }

//    @Test(
//            dataProvider = "testData",
//            description = "Verify Remember Me functionality")
//    @AutomationId("REMEMBER_ME")
//    public void verifyRememberMe(Map<String, String> data) {
//
//        throw new UnsupportedOperationException(
//                "Remember Me feature is not available in SauceDemo.");
//    }
//
//    @Test(
//            dataProvider = "testData",
//            description = "Verify Forgot Password functionality")
//    @AutomationId("FORGOT_PASSWORD")
//    public void verifyForgotPassword(Map<String, String> data) {
//
//        throw new UnsupportedOperationException(
//                "Forgot Password feature is not available in SauceDemo.");
//    }
//
//    @Test(
//            dataProvider = "testData",
//            description = "Verify Session Timeout")
//    @AutomationId("SESSION_TIMEOUT")
//    public void verifySessionTimeout(Map<String, String> data) {
//
//        throw new UnsupportedOperationException(
//                "Session Timeout feature is not available in SauceDemo.");
//    }
}