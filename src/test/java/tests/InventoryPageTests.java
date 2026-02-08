package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryPageTests extends BaseTest{

    //Below test case is for testing of product name appearing in descending order
    @Test(priority = 1)
    public void verifyFilterByNameDescending(){
        LoginPage loginPageObj = new LoginPage(driver);
        loginPageObj.loginToSystem("standard_user", "secret_sauce");

        InventoryPage inventoryPageObj = new InventoryPage(driver);
        inventoryPageObj.sortByNameDesc();

        Assert.assertTrue(
                inventoryPageObj.isProductNameSortedDesc(),
                "Products are NOT sorted by Name (Z to A)"
        );
    }

    //Below test case is for testing of product price appearing in low to high order
    @Test(priority = 2)
    public void verifyFilterByPriceLowToHigh(){
        InventoryPage inventoryPageObj = new InventoryPage(driver);
        inventoryPageObj.sortByPriceLowToHigh();

        Assert.assertTrue(
                inventoryPageObj.isProductPriceSortedLowToHigh(),
                "Products are NOT sorted by Price (Low to High)"
        );
    }

    //Below test case is for testing of items being added to cart and navigating to the cart page
    @Test(priority = 3)
    public void verifyAddItemsAndNavigateToCart(){
        InventoryPage inventoryPageObj = new InventoryPage(driver);

        inventoryPageObj.addItemsToCart();
        inventoryPageObj.goToCart();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart"),
                "User was NOT navigated to cart page"
        );
    }
}
