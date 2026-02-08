package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckOutPageTests extends BaseTest{

    //Below test case helps in testing the complete checkout process
    @Test
    public void completeCheckoutTest(){
        LoginPage loginPageObj = new LoginPage(driver);
        loginPageObj.loginToSystem("standard_user", "secret_sauce");

        InventoryPage ip = new InventoryPage(driver);
        ip.addItemsToCart();
        ip.goToCart();

        CartPage cp = new CartPage(driver);
        cp.clickCheckout();

        CheckOutPage checkOutPageObj = new CheckOutPage(driver);
        checkOutPageObj.fillCheckoutInfo();
        checkOutPageObj.finishCheckout();

        Assert.assertEquals(
                checkOutPageObj.getSuccessMessage(),
                "Thank you for your order!"
        );
    }
}
