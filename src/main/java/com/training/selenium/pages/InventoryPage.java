package com.training.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Day 2/6: Product listing page - demonstrates the Select class for the
 * sort-by dropdown, explicit waits for the product grid, and chaining into
 * CartPage once an item is added.
 */
public class InventoryPage extends BasePage {

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    public InventoryPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfAllElements(inventoryItems));
    }

    public int getProductCount() {
        return inventoryItems.size();
    }

    /** Day 2: Select class usage for a real HTML <select> dropdown. */
    public void sortProductsBy(String visibleText) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(visibleText);
    }

    public String getFirstProductName() {
        return inventoryItems.get(0).findElement(By.className("inventory_item_name")).getText();
    }

    public void addProductToCartByName(String productName) {
        for (WebElement item : inventoryItems) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equalsIgnoreCase(productName)) {
                click(item.findElement(By.tagName("button")));
                return;
            }
        }
        throw new RuntimeException("Product not found on inventory page: " + productName);
    }

    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage(driver);
    }
}
