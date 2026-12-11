package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginpageTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void verifyHomepage() {
        driver.get("https://www.saucedemo.com");

        String expectedTitle = "Swag Labs";
        System.out.println("Expected Title : " + expectedTitle);

        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle);
        System.out.println("Actual Title : " + actualTitle);
    }

    @Test
    public void loginUser(){
        driver.get("https://www.saucedemo.com");

        LoginPage lp = new LoginPage(driver);
        String [] cred = lp.getCredentials();
        lp.userLogin(cred[0],cred[1]);
        lp.loginSuccess();



    }





    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}