package com.saucedemo.reporting;

import java.util.Map;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.saucedemo.framework.utils.ConfigReader;
import com.saucedemo.framework.utils.ScreenshotUtil;

public class ExtentTestListener implements ITestListener {

    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {

        extent = ExtentManager.getInstance();

        ReportLogger.info("Execution Started");
    }

    @Override
    public void onTestStart(ITestResult result) {

        String jiraId = getJiraId(result);

        String className = result.getMethod()
                .getTestClass()
                .getRealClass()
                .getSimpleName();

        String methodName = result.getMethod().getMethodName();

        String testName = jiraId.isBlank()
                ? className + " - " + methodName
                : className + " - " + jiraId + " - " + methodName;

        ExtentTest test = extent.createTest(
                testName,
                result.getMethod().getDescription());

        // Set current test
        ReportLogger.setTest(test);

        // Report Metadata

        test.assignCategory(className);

        // Initial Logs
        ReportLogger.info("Execution Started");
        ReportLogger.info("Class Name : " + className);
        ReportLogger.info("Test Method : " + methodName);

        if (!jiraId.isBlank()) {
            ReportLogger.info("JIRA Test Case : " + jiraId);
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ReportLogger.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ReportLogger.fail(result.getThrowable().toString());

        try {

            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(
                            result.getMethod().getMethodName());

            ReportLogger.getTest()
                    .addScreenCaptureFromPath(
                            screenshotPath,
                            "Failure Screenshot");

        } catch (Exception e) {

            ReportLogger.warning(
                    "Unable to capture screenshot : "
                            + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ReportLogger.skip("Test Skipped");

        if (result.getThrowable() != null) {
            ReportLogger.warning(result.getThrowable().toString());
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        ReportLogger.info("Execution Completed");

        extent.flush();
    }

    /**
     * Extracts JIRA Test Case ID from DataProvider.
     */
    @SuppressWarnings("unchecked")
    private String getJiraId(ITestResult result) {

        Object[] parameters = result.getParameters();

        if (parameters.length > 0 && parameters[0] instanceof Map<?, ?> data) {

            Object jira = data.get("JIRA Test Case ID");

            if (jira != null) {
                return jira.toString();
            }
        }

        return "";
    }
}