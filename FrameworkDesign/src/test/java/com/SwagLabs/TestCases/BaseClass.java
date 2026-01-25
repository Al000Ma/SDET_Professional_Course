package com.SwagLabs.TestCases;

import com.SwagLabs.Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

public class BaseClass {
    public WebDriver driver;
    public LoginPage lp;
    public InventoryPage ip;
    public AddToCartPage ap;
    //public CheckOutPage cp;
    //public OverviewPage op;
    //public PropertiesFile ps;
    //public ExtentReports extent;
    //public ExtentSparkReporter spark;
    //public ExtentTest test;


    @BeforeTest
    public void browserSetup()
    {
        driver=new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        //ps=new PropertiesFile("Config.properties");
        lp=new LoginPage(driver);
        ip=new InventoryPage(driver);
        ap=new AddToCartPage(driver);
        //cp=new CheckOutPage(driver);
        //op=new OverviewPage(driver);
    }

    public void addWait()
    {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @BeforeClass
    public void pageSetUp()
    {
        System.out.println("*****Login*****");
        System.out.println("Title is: "+lp.getAppTitle());
        lp.doLogin("standard_user","secret_sauce");
        //lp.doLogin(ps.getData("uname"), ps.getData("psw"));

        System.out.println("*****Inventory Page*****");
        System.out.println("Total products are: "+ip.getProductCount());
        addWait();
        //test.log(Status.PASS, "Total products calculated");
        ip.getProductName();
        ip.addProductToCart("Sauce Labs Bolt T-Shirt");
        //ip.addProductToCart(ps.getData("pname1"));
        //test.log(Status.PASS, "Product added to cart");
        //addWait();
        //System.out.println("*****Cart Page*****");
        //ap.getCartPage();
        //addWait();
        //ap.doRemoveProduct();
    }
}
