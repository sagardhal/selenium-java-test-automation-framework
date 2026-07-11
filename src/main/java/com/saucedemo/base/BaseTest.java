package com.saucedemo.base;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;

import com.saucedemo.driver.factory.DriverFactory;
import com.saucedemo.framework.annotations.AutomationId;
import com.saucedemo.framework.utils.ConfigReader;
import com.saucedemo.framework.utils.ExcelUtils;
import com.saucedemo.framework.utils.WaitUtility;
import com.saucedemo.reporting.ExtentTestListener;
@Listeners(ExtentTestListener.class)
public class BaseTest {

    // ThreadLocal driver for parallel safety
    private static ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    protected WaitUtility wait;

    private static final String TEST_DATA_PATH = "src/test/resources/testdata/";
    private static final String AUTOMATION_ID_COLUMN = "Automation ID";

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Initialize driver
        DriverFactory.initializeDriver();
        WebDriver driver = DriverFactory.getDriver();
        driverThread.set(driver);

        // Initialize WaitUtility
        wait = new WaitUtility(driver);

        // Navigate to base URL
        driver.get(ConfigReader.getProperty("base.url"));
    }
 
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (driverThread.get() != null) {
                driverThread.get().quit();
                driverThread.remove();
            }
        } catch (Exception e) {
            System.err.println("Exception during teardown: " + e.getMessage());
        }
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    @DataProvider(name = "testData")
    public Object[][] getTestData(Method method) throws Exception {
        AutomationId automationId = method.getAnnotation(AutomationId.class);

        if (automationId == null) {
            throw new RuntimeException(
                "@AutomationId annotation is missing for method : " + method.getName());
        }

        String automationFlow = automationId.value();
        String className = method.getDeclaringClass().getSimpleName();
        String filePath = TEST_DATA_PATH + className + ".xlsx";

        Map<String, String>[] excelData = ExcelUtils.getData(filePath, true);
        List<Map<String, String>> matchedRows = new ArrayList<>();

        for (Map<String, String> row : excelData) {
            String automationIdFromExcel = row.get(AUTOMATION_ID_COLUMN);
            if (automationIdFromExcel != null &&
                automationIdFromExcel.trim().equalsIgnoreCase(automationFlow)) {
                matchedRows.add(row);
            }
        }

        if (matchedRows.isEmpty()) {
            throw new RuntimeException(
                "\nNo matching test data found."
                + "\nAutomation ID : " + automationFlow
                + "\nMethod        : " + method.getName()
                + "\nExcel File    : " + filePath);
        }

        Object[][] data = new Object[matchedRows.size()][1];
        for (int i = 0; i < matchedRows.size(); i++) {
            data[i][0] = matchedRows.get(i);
        }

        return data;
    }
}
