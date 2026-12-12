package com.saucedemo.tests;
import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.saucedemo.testdata.LoginTestData;

public class LoginpageTest extends BaseTest{

    @Test(dataProvider = "loginData", dataProviderClass = LoginTestData.class)
    public void verifyLogin(String username, String password,
                            boolean expectedResult, String expectedError) {

        driver.get("https://www.saucedemo.com");

        LoginPage lp = new LoginPage(driver);
        lp.userLogin(username, password);

        if (expectedResult) {

            Assert.assertTrue(lp.loginSuccess(),
                    "Expected login to succeed");

        } else {

            Assert.assertTrue(lp.ErrorMessageDisplayed(),
                    "Expected error message was not displayed");

            String actualError = lp.getErrorMessage();

            System.out.println("Actual Error: " + actualError);
            System.out.println("Expected Error: " + expectedError);

            Assert.assertEquals(actualError, expectedError);
        }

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

}