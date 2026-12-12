
package com.saucedemo.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    public static WebDriver createDriver(String browser) {

        WebDriver driver ;

        switch (browser) {

            case "chrome":
                driver = new ChromeDriver();
                System.out.println("Chrome Browser Selected");
                break;

            case "firefox":
                driver = new FirefoxDriver();
                System.out.println("Firefox Browser Selected");
                break;

            case "edge":
                driver =new EdgeDriver();
                System.out.println("Edge Browser Selected");
                break;

            default:
                throw new IllegalArgumentException("Unsupported Browser : "+ browser);
        }

        return driver;
    }
}
