package com.saucedemo.base;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    protected WebDriver driver;

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser", "chrome");
        WebDriver webDriver = DriverFactory.createDriver(browser);
        driverThread.set(webDriver);
        driver = webDriver;

        driver.get(ConfigReader.get("baseUrl", "https://www.saucedemo.com"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver webDriver = driverThread.get();
        if (webDriver != null) {
            webDriver.quit();
            driverThread.remove();
            driver = null;
        }
    }
}