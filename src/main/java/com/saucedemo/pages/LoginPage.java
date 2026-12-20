package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement cart;

    @FindBy(xpath = "//h3[@role='alert']")
    private WebElement error_message;

    public String[] getCredentials() {
        String[] getUsernames = acceptedUsernames.getText().split("\\R");
        String[] getUserpass = acceptedPassword.getText().split("\\R");
        return new String[]{getUsernames[1], getUserpass[1]};
    }

    public void userLogin(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(usernameField)).clear();
        usernameField.sendKeys(username);

        passwordField.clear();
        passwordField.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean loginSuccess() {
        return wait.until(ExpectedConditions.visibilityOf(cart)).isDisplayed();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(error_message)).getText();
    }

    public boolean ErrorMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(error_message)).isDisplayed();
    }
}