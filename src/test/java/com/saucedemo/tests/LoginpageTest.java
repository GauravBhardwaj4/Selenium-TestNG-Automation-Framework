package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginpageTest extends BaseTest {

    @Test
    public void verifyHomepage(){
        driver.get("https://www.saucedemo.com");

        String expectedTitle ="Swag Labs";
        System.out.println("Expected Title : " +expectedTitle);

        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle,expectedTitle);
        System.out.println("Actual Title : " +actualTitle);

        System.out.println("Login Page Test Completed");

    }
}
