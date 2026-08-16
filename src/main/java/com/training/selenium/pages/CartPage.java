package com.training.selenium.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Day 6: Final page object in the chained flow LoginPage -> InventoryPage -> CartPage.
 */
public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "checkout_button")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getItemCount() {
        return cartItems.size();
    }

    public boolean containsProduct(String productName) {
        return cartItems.stream()
                .anyMatch(item -> item.getText().contains(productName));
    }
}
