package com.saucedemo.driver.options;

import org.openqa.selenium.edge.EdgeOptions;

public final class EdgeOptionsBuilder {

    private EdgeOptionsBuilder() {
    }

    public static EdgeOptions build(boolean headless) {

        EdgeOptions options = new EdgeOptions();

        if (headless) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--inprivate");

        return options;
    }
}