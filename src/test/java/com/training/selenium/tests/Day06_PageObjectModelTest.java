package com.training.selenium.tests;

import com.training.selenium.pages.CartPage;
import com.training.selenium.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * DAY 6: Page Object Model with Page Factory
 * -------------------------------------------
 * Demonstrates the fluent, chained style POM enables:
 *   loginPage.login(...) -> InventoryPage -> CartPage
 * The test itself never touches a single locator directly.
 *
 * Site under test: https://www.saucedemo.com (free public demo site).
 */
public class Day06_PageObjectModelTest extends BaseTest {

    @Test(description = "Successful login navigates to the Inventory page")
    public void testSuccessfulLogin() {
        InventoryPage inventoryPage = loginPage().login("standard_user", "secret_sauce");
        Assert.assertTrue(inventoryPage.getProductCount() > 0, "Inventory page should list products after login");
    }

    @Test(description = "Invalid login shows the expected error message")
    public void testInvalidLoginShowsError() {
        String error = loginPage()
                .loginExpectingFailure("standard_user", "wrong_password")
                .getErrorMessage();
        Assert.assertTrue(error.toLowerCase().contains("username and password"), "Expected an invalid-credentials error message");
    }

    @Test(description = "End-to-end: login -> sort products -> add to cart -> verify cart")
    public void testAddProductToCartEndToEnd() {
        InventoryPage inventoryPage = loginPage().login("standard_user", "secret_sauce");

        inventoryPage.sortProductsBy("Name (A to Z)");
        String productName = inventoryPage.getFirstProductName();

        inventoryPage.addProductToCartByName(productName);
        CartPage cartPage = inventoryPage.goToCart();

        Assert.assertEquals(cartPage.getItemCount(), 1, "Cart should contain exactly one item");
        Assert.assertTrue(cartPage.containsProduct(productName), "Cart should contain the product that was added");
    }
}
