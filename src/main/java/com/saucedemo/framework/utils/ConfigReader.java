package com.saucedemo.framework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        loadProperties();
    }

    private ConfigReader() {
    }

    /**
     * Loads config.properties from classpath.
     */
    private static void loadProperties() {

        try (InputStream input =
                     ConfigReader.class.getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties not found.");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    /**
     * Returns property value.
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Returns browser.
     *
     * Priority:
     * -Dbrowser
     * config.properties
     */
    public static String getBrowser() {

        return System.getProperty(
                "browser",
                properties.getProperty("browser"));
    }

    /**
     * Returns execution mode.
     *
     * local
     * grid
     */
    public static String getExecutionMode() {

        return System.getProperty(
                "execution",
                properties.getProperty("execution", "local"));
    }

    /**
     * Returns headless mode.
     */
    public static boolean isHeadless() {

        return Boolean.parseBoolean(
                System.getProperty(
                        "headless",
                        properties.getProperty("headless", "false")));
    }

    /**
     * Returns execution environment.
     *
     * qa
     * stage
     * prod
     */
    public static String getEnvironment() {

        return System.getProperty(
                "env",
                properties.getProperty("env", "qa"));
    }

    /**
     * Selenium Grid URL.
     */
    public static String getGridUrl() {

        return System.getProperty(
                "grid.url",
                properties.getProperty("grid.url"));
    }

    /**
     * Base URL.
     */
    public static String getBaseUrl() {

        return properties.getProperty("base.url");
    }

    /**
     * Test data file.
     */
    public static String getTestDataFile() {

        return properties.getProperty("testDataFile");
    }
    public static String getTester() {
        return properties.getProperty("tester");
    }
}