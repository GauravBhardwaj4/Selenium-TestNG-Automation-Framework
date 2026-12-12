package com.saucedemo.testdata;

import org.testng.annotations.DataProvider;

public class LoginTestData {

    @DataProvider(name="loginData")
    public static Object[][] getLoginData(){
        Object[][] loginData = {

                {"standard_user", "secret_sauce", true, ""},

                {"standard_user", "wrong_password", false,
                        "Epic sadface: Username and password do not match any user in this service"},

                {"wrong_user", "secret_sauce", false,
                        "Epic sadface: Username and password do not match any user in this service"},

                {"locked_out_user", "secret_sauce", false,
                        "Epic sadface: Sorry, this user has been locked out."}
        };
        return loginData;
    }
}
