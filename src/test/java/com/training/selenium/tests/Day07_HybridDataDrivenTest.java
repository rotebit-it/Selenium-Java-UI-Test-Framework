package com.training.selenium.tests;

import com.training.selenium.pages.InventoryPage;
import com.training.selenium.utils.CSVDataReader;
import com.training.selenium.utils.JSONDataReader;
import com.training.selenium.utils.OrderTestData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

/**
 * DAY 7: Hybrid Framework - CSV & JSON Data Handling
 * -----------------------------------------------------
 * testLoginWithCsvData()   -> data-driven from login_users.csv
 * testOrderDataFromJson()  -> data-driven from nested orders.json
 *
 * Both DataProviders feed straight into the @Test method's parameters -
 * the test itself has no idea whether the data came from CSV or JSON.
 */
public class Day07_HybridDataDrivenTest extends BaseTest {

    @DataProvider(name = "loginCsvData")
    public Object[][] loginCsvData() {
        return CSVDataReader.readCSV("src/test/resources/testdata/login_users.csv");
    }

    @Test(dataProvider = "loginCsvData", description = "Login test driven entirely by login_users.csv")
    public void testLoginWithCsvData(String username, String password, String expectedResult) {
        switch (expectedResult) {
            case "SUCCESS":
                InventoryPage inventoryPage = loginPage().login(username, password);
                Assert.assertTrue(inventoryPage.getProductCount() > 0);
                break;
            case "LOCKED_OUT":
            case "INVALID":
                String error = loginPage().loginExpectingFailure(username, password).getErrorMessage();
                Assert.assertFalse(error.isEmpty(), "An error message should be shown for: " + expectedResult);
                break;
            default:
                Assert.fail("Unknown expectedResult in CSV: " + expectedResult);
        }
    }

    @DataProvider(name = "orderJsonData")
    public Object[][] orderJsonData() {
        List<OrderTestData> orders = JSONDataReader.readJSONList(
                "src/test/resources/testdata/orders.json", OrderTestData.class);
        return JSONDataReader.toDataProviderArray(orders);
    }

    @Test(dataProvider = "orderJsonData", description = "Add-to-cart test driven by nested orders.json")
    public void testOrderDataFromJson(OrderTestData order) {
        InventoryPage inventoryPage = loginPage().login("standard_user", "secret_sauce");

        for (String item : order.getItems()) {
            inventoryPage.addProductToCartByName(item);
        }

        System.out.println("Processed order for " + order.getCustomerName()
                + " (" + order.getAddress().getCity() + ") with items: " + order.getItems());

        Assert.assertEquals(inventoryPage.goToCart().getItemCount(), order.getItems().size(),
                "Cart item count should match the number of items in the JSON order for " + order.getCustomerName());
    }
}
