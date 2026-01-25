package com.SwagLabs.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage
{
    public WebDriver driver;

    public AddToCartPage(WebDriver driver)
    {
        this.driver=driver;
    }
    //locators
    By removebtn=By.xpath("//button[text()='Remove']");
    By continuebtn=By.id("continue-shopping");
    By checkoutbtn=By.id("checkout");
    By cartbtn=By.xpath("//a[@class='shopping_cart_link']");

    //methods
    public void getToCartPage()
    {
        driver.findElement(cartbtn).click();
        //Utility.getScreenshot(driver);
    }
    public void doRemoveProduct()
    {
        driver.findElement(removebtn).click();
        System.out.println("Product removed successfuly");
        //Utility.getScreenshot(driver);
    }
    public void doContinueShopping()
    {
        driver.findElement(continuebtn).click();
        System.out.println("Inventory page will open");
        //Utility.getScreenshot(driver);
    }
    public void doCheckOut()
    {
        driver.findElement(checkoutbtn).click();
        //Utility.getScreenshot(driver);
        System.out.println("Navigate to Checkout Page");

    }
}
