package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(id="user-name")
    private WebElement usernameField;

    @FindBy(id="password")
    private WebElement passwordField;

    @FindBy(id="id=login-button")
    private WebElement loginButton;

    @FindBy(id="login_credentials")
    private WebElement acceptedUsernames;

    @FindBy(className="login_password")
    private WebElement acceptedPassword;

    public void getCredentials(){

    }

}
