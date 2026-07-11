package com.saucedemo.reporting;

import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.aventstack.extentreports.ExtentTest;

public final class ReportLogger {

    private ReportLogger() {
    }

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private static final Logger LOG =
            LoggerFactory.getLogger(ReportLogger.class);

    public static void setTest(ExtentTest test) {
        TEST.set(test);
    }

    public static ExtentTest getTest() {
        return TEST.get();
    }

    public static void unload() {
        TEST.remove();
    }

    private static void logToExtent(Consumer<ExtentTest> action) {

        ExtentTest test = getTest();

        if (test != null) {
            action.accept(test);
        }
    }

    public static void info(String message) {

        logToExtent(test -> test.info(message));

        LOG.info(message);
    }

    public static void pass(String message) {

        logToExtent(test -> test.pass(message));

        LOG.info("[PASS] {}", message);
    }

    public static void fail(String message) {

        logToExtent(test -> test.fail(message));

        LOG.error("[FAIL] {}", message);
    }

    public static void warning(String message) {

        logToExtent(test -> test.warning(message));

        LOG.warn("[WARN] {}", message);
    }

    public static void skip(String message) {

        logToExtent(test -> test.skip(message));

        LOG.warn("[SKIP] {}", message);
    }
}