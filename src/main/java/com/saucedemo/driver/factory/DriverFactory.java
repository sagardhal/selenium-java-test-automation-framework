package com.saucedemo.driver.factory;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.saucedemo.driver.enums.Browser;
import com.saucedemo.driver.enums.ExecutionMode;
import com.saucedemo.driver.options.ChromeOptionsBuilder;
import com.saucedemo.driver.options.EdgeOptionsBuilder;
import com.saucedemo.driver.options.FirefoxOptionsBuilder;
import com.saucedemo.framework.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public final class DriverFactory {

    private DriverFactory() {
    }

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    /**
     * Initialize WebDriver
     */
    public static void initializeDriver() {

        ExecutionMode executionMode =
                ExecutionMode.fromString(ConfigReader.getExecutionMode());

        Browser browser =
                Browser.fromString(ConfigReader.getBrowser());

        boolean headless = ConfigReader.isHeadless();

        WebDriver driver;

        switch (executionMode) {

            case LOCAL:
                driver = createLocalDriver(browser, headless);
                break;

            case GRID:
                driver = createRemoteDriver(browser, headless);
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported execution mode : " + executionMode);
        }

        DRIVER.set(driver);

        configureDriver(driver);
    }

    /**
     * Creates Local WebDriver.
     */
    private static WebDriver createLocalDriver(Browser browser,
                                               boolean headless) {

        switch (browser) {

            case CHROME:

                WebDriverManager.chromedriver().setup();

                return new ChromeDriver(
                        ChromeOptionsBuilder.build(headless));

            case FIREFOX:

                WebDriverManager.firefoxdriver().setup();

                return new FirefoxDriver(
                        FirefoxOptionsBuilder.build(headless));

            case EDGE:

                WebDriverManager.edgedriver().setup();

                return new EdgeDriver(
                        EdgeOptionsBuilder.build(headless));

            default:

                throw new IllegalArgumentException(
                        "Unsupported Browser : " + browser);
        }
    }

    /**
     * Creates Remote WebDriver for Selenium Grid.
     */
    private static WebDriver createRemoteDriver(Browser browser,
                                                boolean headless) {

        String gridUrl = ConfigReader.getGridUrl();

        try {

            switch (browser) {

                case CHROME:

                    return new RemoteWebDriver(
                            new URL(gridUrl),
                            ChromeOptionsBuilder.build(headless));

                case FIREFOX:

                    return new RemoteWebDriver(
                            new URL(gridUrl),
                            FirefoxOptionsBuilder.build(headless));

                case EDGE:

                    return new RemoteWebDriver(
                            new URL(gridUrl),
                            EdgeOptionsBuilder.build(headless));

                default:

                    throw new IllegalArgumentException(
                            "Unsupported Browser : " + browser);
            }

        } catch (MalformedURLException e) {

            throw new RuntimeException(
                    "Invalid Grid URL : " + gridUrl, e);
        }
    }

    /**
     * Common Driver Configuration
     */
    private static void configureDriver(WebDriver driver) {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.valueOf(ConfigReader.getProperty("implicit.wait"))));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.valueOf(ConfigReader.getProperty("page.load.timeout"))));

        driver.manage().deleteAllCookies();

        driver.manage().window().maximize();
    }

    /**
     * Returns current thread driver.
     */
    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    /**
     * Quits current thread driver.
     */
    public static void quitDriver() {

        if (DRIVER.get() != null) {

            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}