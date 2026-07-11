package com.saucedemo.reporting;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.saucedemo.framework.utils.ConfigReader;

public final class ExtentManager {

	private static ExtentReports extent;

	private ExtentManager() {
	}

	public static synchronized ExtentReports getInstance() {
		String browser = ConfigReader.getBrowser();

		if (extent == null) {

			String reportName = "ExtentReport_"+browser +"_"
					+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".html";

			ExtentSparkReporter spark = new ExtentSparkReporter("reports/" + reportName);

			spark.config().setReportName("SauceDemo Automation Report");
			spark.config().setDocumentTitle("Extent Report");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			addSystemInformation();
		}

		return extent;
	}

	/**
	 * Adds execution details to the report.
	 */
	private static void addSystemInformation() {

		extent.setSystemInfo("Framework", "Selenium Java + TestNG");

		extent.setSystemInfo("Environment", ConfigReader.getEnvironment().toUpperCase());
		extent.setSystemInfo("Author", ConfigReader.getTester().toUpperCase());
		extent.setSystemInfo("Execution Mode", ConfigReader.getExecutionMode().toUpperCase());

		extent.setSystemInfo("Browser", ConfigReader.getBrowser().toUpperCase());

		extent.setSystemInfo("Headless", String.valueOf(String.valueOf(ConfigReader.isHeadless()).toUpperCase()));

		extent.setSystemInfo("Base URL", ConfigReader.getBaseUrl());

		extent.setSystemInfo("Java Version", System.getProperty("java.version"));

		extent.setSystemInfo("Operating System", System.getProperty("os.name"));

		extent.setSystemInfo("OS Version", System.getProperty("os.version"));

		extent.setSystemInfo("User", System.getProperty("user.name"));

	}
}