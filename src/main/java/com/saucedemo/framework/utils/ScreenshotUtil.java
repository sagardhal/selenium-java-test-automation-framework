package com.saucedemo.framework.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.saucedemo.base.BaseTest;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {
	public static String captureScreenshot(String testName) {
	    try {
	        File srcFile = ((TakesScreenshot) BaseTest.getDriver()).getScreenshotAs(OutputType.FILE);
	        String destPath = System.getProperty("user.dir") + "/reports/screenshots/" + testName + ".png";
	        File destFile = new File(destPath);
	        FileUtils.copyFile(srcFile, destFile);
	        return destPath; // absolute path
	    } catch (Exception e) {
	        throw new RuntimeException("Screenshot capture failed: " + e.getMessage());
	    }
	}
}