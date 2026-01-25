package com.SwagLabs.TestCases;

import org.testng.annotations.Test;

public class AddToCartPageTest extends BaseClass
{
    @Test(priority=1)
    public void verifyCartPage()
    {
        ap.getToCartPage();
    }
    @Test(priority=2)
    public void verifyRemoveProduct()
    {
        ap.doRemoveProduct();
        addWait();
    }
    @Test(priority=3)
    public void verifyContinueShopping()
    {
        ap.doContinueShopping();
        addWait();
        ip.addProductToCart("Sauce Labs Backpack");
        addWait();
        ap.getToCartPage();
    }
    @Test(priority=4)
    public void verifyCheckoutPage()
    {
        ap.doCheckOut();
    }
}
