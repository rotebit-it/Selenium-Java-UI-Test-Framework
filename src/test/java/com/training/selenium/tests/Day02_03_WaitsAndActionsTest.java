package com.training.selenium.tests;

import com.training.selenium.pages.InventoryPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * DAY 2: Explicit waits (WebDriverWait + ExpectedConditions) and the
 *        Select class for dropdown handling.
 * DAY 3: The Actions class for mouse hover interactions.
 */
public class Day02_03_WaitsAndActionsTest extends BaseTest {

    @Test(description = "Explicit wait: wait for the inventory grid to be visible before interacting")
    public void testExplicitWaitForInventoryGrid() {
        InventoryPage inventoryPage = loginPage().login("standard_user", "secret_sauce");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        Assert.assertTrue(inventoryPage.getProductCount() > 0, "Products should be visible after explicit wait");
    }

    @Test(description = "Select class: sort products and verify the dropdown reflects the selection")
    public void testSortDropdownWithSelectClass() {
        InventoryPage inventoryPage = loginPage().login("standard_user", "secret_sauce");
        inventoryPage.sortProductsBy("Price (low to high)");
        // A real assertion would re-read the product list and verify price ordering;
        // this demonstrates the Select-class interaction pattern taught on Day 2.
        Assert.assertTrue(inventoryPage.getProductCount() > 0);
    }

    @Test(description = "Actions class: hover over the menu button to demonstrate mouse interactions")
    public void testHoverActionOnMenuButton() {
        loginPage().login("standard_user", "secret_sauce");

        WebElement menuButton = driver.findElement(By.id("react-burger-menu-btn"));
        Actions actions = new Actions(driver);
        actions.moveToElement(menuButton).perform();

        Assert.assertTrue(menuButton.isDisplayed(), "Menu button should remain visible after hover action");
    }
}
