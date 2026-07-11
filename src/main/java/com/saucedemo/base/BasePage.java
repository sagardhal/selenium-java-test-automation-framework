package com.saucedemo.base;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.saucedemo.driver.factory.DriverFactory;
import com.saucedemo.framework.utils.WaitUtility;

import java.util.ArrayList;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtility wait;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WaitUtility(driver);
    }

    /**
     * Click on an element
     */
    protected void click(By locator) {
        wait.waitForElementToBeClickable(locator).click();
    }

    /**
     * Enter text
     */
    protected void type(By locator, String text) {
        WebElement element = wait.waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get text from element
     */
    protected String getText(By locator) {
        return wait.waitForVisibility(locator).getText().trim();
    }

    /**
     * Check if element is displayed
     */
    protected boolean isDisplayed(By locator) {
        try {
            return wait.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if element exists
     */
    protected boolean isElementPresent(By locator) {
        return driver.findElements(locator).size() > 0;
    }

    /**
     * Select dropdown by visible text
     */
    protected void selectByVisibleText(By locator, String text) {
        Select select = new Select(wait.waitForVisibility(locator));
        select.selectByVisibleText(text);
    }

    /**
     * Select dropdown by value
     */
    protected void selectByValue(By locator, String value) {
        Select select = new Select(wait.waitForVisibility(locator));
        select.selectByValue(value);
    }

    /**
     * Select dropdown by index
     */
    protected void selectByIndex(By locator, int index) {
        Select select = new Select(wait.waitForVisibility(locator));
        select.selectByIndex(index);
    }

    /**
     * Get list of texts
     */
    protected List<String> getElementsText(By locator) {

        List<WebElement> elements =
                wait.waitForVisibilityOfAllElements(locator);

        List<String> textList = new ArrayList<>();

        for (WebElement element : elements) {
            textList.add(element.getText().trim());
        }

        return textList;
    }

    /**
     * Get WebElement
     */
    protected WebElement getElement(By locator) {
        return wait.waitForVisibility(locator);
    }

    /**
     * Get List<WebElement>
     */
    protected List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }

    /**
     * Get current page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Get current URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Wait until element disappears
     */
    protected void waitUntilInvisible(By locator) {
        wait.waitForInvisibility(locator);
    }

    /**
     * Scroll into view
     */
    protected void scrollToElement(By locator) {
        wait.scrollToElement(locator);
    }

    /**
     * JavaScript Click
     */
    protected void jsClick(By locator) {
        wait.javascriptClick(locator);
    }

    /**
     * JavaScript SendKeys
     */
    protected void jsType(By locator, String text) {
        wait.javascriptSendKeys(locator, text);
    }

    /**
     * Get attribute
     */
    protected String getAttribute(By locator, String attribute) {
        return wait.waitForVisibility(locator).getAttribute(attribute);
    }

    /**
     * Check checkbox
     */
    protected void check(By locator) {
        WebElement element = wait.waitForElementToBeClickable(locator);

        if (!element.isSelected()) {
            element.click();
        }
    }

    /**
     * Uncheck checkbox
     */
    protected void uncheck(By locator) {
        WebElement element = wait.waitForElementToBeClickable(locator);

        if (element.isSelected()) {
            element.click();
        }
    }

}