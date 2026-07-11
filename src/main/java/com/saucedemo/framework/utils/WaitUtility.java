package com.saucedemo.framework.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class WaitUtility {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final int TIMEOUT = 20;
    private static final int POLLING = 2;

    public WaitUtility(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }

    /**
     * Wait for element visibility
     */
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be clickable
     */
    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for presence of element
     */
    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Wait for all elements
     */
    public List<WebElement> waitForVisibilityOfAllElements(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Wait until invisible
     */
    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for alert
     */
    public Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Wait for title
     */
    public boolean waitForTitleContains(String title) {
        return wait.until(ExpectedConditions.titleContains(title));
    }

    /**
     * Wait for URL
     */
    public boolean waitForUrlContains(String url) {
        return wait.until(ExpectedConditions.urlContains(url));
    }

    /**
     * Wait for text
     */
    public boolean waitForText(By locator, String text) {
        return wait.until(ExpectedConditions.textToBe(locator, text));
    }

    /**
     * Fluent Wait
     */
    public WebElement fluentWait(By locator) {

        FluentWait<WebDriver> fluentWait =
                new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(30))
                        .pollingEvery(Duration.ofSeconds(POLLING))
                        .ignoring(NoSuchElementException.class)
                        .ignoring(StaleElementReferenceException.class);

        return fluentWait.until(new Function<WebDriver, WebElement>() {
            @Override
            public WebElement apply(WebDriver driver) {

                WebElement element = driver.findElement(locator);

                if (element.isDisplayed()) {
                    return element;
                }

                return null;
            }
        });
    }

    /**
     * Wait for page load
     */
    public void waitForPageLoad() {

        WebDriverWait pageWait =
                new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));

        pageWait.until(new ExpectedCondition<Boolean>() {

            @Override
            public Boolean apply(WebDriver driver) {

                JavascriptExecutor js = (JavascriptExecutor) driver;

                return js.executeScript(
                        "return document.readyState")
                        .toString()
                        .equals("complete");
            }
        });
    }

    /**
     * JavaScript Click
     */
    public void javascriptClick(By locator) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                waitForVisibility(locator));
    }

    /**
     * JavaScript Send Keys
     */
    public void javascriptSendKeys(By locator, String value) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement element = waitForVisibility(locator);

        js.executeScript(
                "arguments[0].value=arguments[1]",
                element,
                value);
    }

    /**
     * Scroll to element
     */
    public void scrollToElement(By locator) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth',block:'center'});",
                waitForVisibility(locator));
    }

    /**
     * Scroll to bottom
     */
    public void scrollToBottom() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollTo(0,document.body.scrollHeight)");
    }

    /**
     * Scroll to top
     */
    public void scrollToTop() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollTo(0,0)");
    }

    /**
     * Accept Alert
     */
    public void acceptAlert() {
        waitForAlert().accept();
    }

    /**
     * Dismiss Alert
     */
    public void dismissAlert() {
        waitForAlert().dismiss();
    }

    /**
     * Get Alert Text
     */
    public String getAlertText() {
        return waitForAlert().getText();
    }

    /**
     * Switch to Frame
     */
    public void switchToFrame(By locator) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    /**
     * Switch to Default Content
     */
    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

}