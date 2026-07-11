package com.saucedemo.driver.options;

import org.openqa.selenium.firefox.FirefoxOptions;

public final class FirefoxOptionsBuilder {

    private FirefoxOptionsBuilder() {
    }

    public static FirefoxOptions build(boolean headless) {

        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("-headless");
        }

        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("signon.rememberSignons", false);
        options.addPreference("browser.privatebrowsing.autostart", true);

        return options;
    }
}