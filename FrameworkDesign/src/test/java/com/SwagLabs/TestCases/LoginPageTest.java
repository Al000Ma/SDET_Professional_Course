package com.SwagLabs.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseClass
{
    @Test(priority=1)
    public void verifyUrl()
    {
        Assert.assertTrue(lp.getAppUrl().contains("sauce"),"Url text didn't match");
        System.out.println("Url text matched");
    }
    @Test(priority=2)
    public void verifyTitle()
    {
        Assert.assertTrue(lp.getAppTitle().contains("Labs"),"Title didn't match");
        System.out.println("Title matched");
    }
    @Test(priority=3)
    public void verifyLogin()
    {
        lp.doLogin("standard_user", "secret_sauce");
        Assert.assertTrue(lp.getAppUrl().contains("inventory"),"Login failed");
        System.out.println("Login pass");
    }
}
