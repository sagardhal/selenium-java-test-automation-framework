package com.saucedemo.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.constants.AutomationIds;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class ProductsTests extends BaseTest {

    @Test(dataProvider = "testData",
            description = "Verify all products are displayed")
    @AutomationId(AutomationIds.VERIFY_PRODUCTS)
    public void verifyProductsDisplayed(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage =
                loginPage.login(data.get("Username"), data.get("Password"));

        assertTrue(productsPage.isProductsPageDisplayed(),
                "Products page should be displayed.");

        assertEquals(productsPage.getProductCount(),
        		  (int) Double.parseDouble(data.get("Expected Product Count")));    }

    @Test(dataProvider = "testData",
            description = "Verify sorting functionality")
    @AutomationId(AutomationIds.SORT_PRODUCTS)
    public void verifySortProducts(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage =
                loginPage.login(data.get("Username"), data.get("Password"));

        productsPage.sortProducts(data.get("Sort Option"));

        List<String> actualProducts = productsPage.getProductNames();

        assertTrue(productsPage.verifySorting(
                actualProducts,
                data.get("Sort Option")));
    }

    @Test(dataProvider = "testData",
            description = "Verify adding a single product to cart")
    @AutomationId(AutomationIds.ADD_SINGLE_PRODUCT)
    public void verifyAddSingleProduct(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage =
                loginPage.login(data.get("Username"), data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));

        assertEquals(productsPage.getCartBadgeCount(), 1);
    }

    @Test(dataProvider = "testData",
            description = "Verify adding multiple products")
    @AutomationId(AutomationIds.ADD_MULTIPLE_PRODUCTS)
    public void verifyAddMultipleProducts(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage =
                loginPage.login(data.get("Username"), data.get("Password"));

        String[] products =
                data.get("Products").split(",");

        for (String product : products) {

            productsPage.addProductToCart(product.trim());
        }

        assertEquals(productsPage.getCartBadgeCount(),
                products.length);
    }

    @Test(dataProvider = "testData",
            description = "Verify removing product from cart")
    @AutomationId(AutomationIds.REMOVE_PRODUCT)
    public void verifyRemoveProduct(Map<String, String> data) {

        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage =
                loginPage.login(data.get("Username"), data.get("Password"));

        productsPage.addProductToCart(data.get("Product Name"));
        productsPage.removeProductFromCart(data.get("Product Name"));

        assertEquals(productsPage.getCartBadgeCount(), 0);
    }
}