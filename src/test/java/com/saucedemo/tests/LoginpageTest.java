package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.testdata.LoginTestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginpageTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = LoginTestData.class, groups = {"regression"})
    public void verifyLogin(String username, String password,
                            boolean expectedResult, String expectedError) {

        LoginPage lp = new LoginPage(driver);
        lp.userLogin(username, password);

        if (expectedResult) {
            Assert.assertTrue(lp.loginSuccess(), "Expected login to succeed");
        } else {
            Assert.assertTrue(lp.ErrorMessageDisplayed(), "Expected error message was not displayed");
            String actualError = lp.getErrorMessage();
            Assert.assertEquals(actualError, expectedError);
        }
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyHomepage() {
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }
}