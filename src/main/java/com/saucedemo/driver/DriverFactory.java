package com.saucedemo.driver;

import com.saucedemo.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    public static WebDriver createDriver(String browser) {
        String selectedBrowser = (browser == null || browser.isBlank())
                ? ConfigReader.get("browser", "chrome")
                : browser;

        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", ConfigReader.get("headless", "false"))
        );

        String normalized = selectedBrowser.trim().toLowerCase();

        switch (normalized) {
            case "chrome": {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                if (headless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--window-size=1920,1080");
                } else {
                    options.addArguments("--start-maximized");
                }
                System.out.println("Chrome Browser Selected (headless=" + headless + ")");
                return new ChromeDriver(options);
            }

            case "firefox": {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless");
                }
                System.out.println("Firefox Browser Selected (headless=" + headless + ")");
                return new FirefoxDriver(options);
            }

            case "edge": {
                EdgeOptions options = new EdgeOptions();
                options.addArguments("--disable-notifications");
                if (headless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--window-size=1920,1080");
                }
                System.out.println("Edge Browser Selected (headless=" + headless + ")");
                return new EdgeDriver(options);
            }

            default:
                throw new IllegalArgumentException("Unsupported Browser : " + browser);
        }
    }
}