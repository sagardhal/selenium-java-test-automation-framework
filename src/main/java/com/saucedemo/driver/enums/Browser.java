package com.saucedemo.driver.enums;

public enum Browser {

    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge");

    private final String browserName;

    Browser(String browserName) {
        this.browserName = browserName;
    }

    public String getBrowserName() {
        return browserName;
    }

    /**
     * Converts a string to Browser enum.
     */
    public static Browser fromString(String browser) {

        if (browser == null || browser.trim().isEmpty()) {
            throw new IllegalArgumentException("Browser cannot be null or empty.");
        }

        for (Browser value : Browser.values()) {
            if (value.browserName.equalsIgnoreCase(browser.trim())) {
                return value;
            }
        }

        throw new IllegalArgumentException(
                "Unsupported browser: " + browser
                        + ". Supported browsers are: chrome, firefox, edge");
    }
}