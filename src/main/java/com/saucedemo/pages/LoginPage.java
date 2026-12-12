package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Arrays;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(id = "login_credentials")
    private WebElement acceptedUsernames;

    @FindBy(className = "login_password")
    private WebElement acceptedPassword;

    @FindBy(xpath ="//a[@class='shopping_cart_link']")
    private WebElement cart;

    @FindBy(xpath="//h3[@role='alert']")
    private WebElement error_message;

    public String [] getCredentials() {

        String usernames = acceptedUsernames.getText();
        String [] getUsernames= usernames.split("\\R");
        System.out.println("UserName : "+getUsernames[1]);

        String getpassword = acceptedPassword.getText();
        String [] getUserpass = getpassword.split("\\R");
        System.out.println("PassWord : "+getUserpass[1]);

        String user = getUsernames[1];
        String pass = getUserpass[1];
        String[] credentials = {user, pass};
        return credentials;
    }


    public void userLogin(String username, String password){
        usernameField.click();
        usernameField.sendKeys(username);
        passwordField.click();
        passwordField.sendKeys(password);
        loginButton.click();
    }

    public boolean loginSuccess(){
         return cart.isDisplayed();
    }
    public String getErrorMessage(){
        return error_message.getText();
    }
    public boolean ErrorMessageDisplayed(){
        return error_message.isDisplayed();
    }

}