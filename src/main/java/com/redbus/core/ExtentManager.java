package com.redbus.core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * ExtentManager handles initialization and lifecycle of ExtentReports.
 * It ensures thread-safety for parallel execution.
 */
public class ExtentManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // Initialize ExtentReports once
    public static synchronized void init() {
        if (extent == null) {
            String reportPath = ConfigManager.getReportsDir() + "/ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setDocumentTitle("Red Bus Automation Report");
            spark.config().setReportName("Functional Test Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            // Add system info
            extent.setSystemInfo("Application", "Red Bus");
            extent.setSystemInfo("Tester", System.getProperty("user.name"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Browser", ConfigManager.getBrowser().name());
        }
    }

    // Start a new test node
    public static synchronized void startTest(String testName) {
        init();
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
    }

    // Get current test instance
    public static synchronized ExtentTest getTest() {
        return test.get();
    }

    // End test and flush report
    public static synchronized void endTest() {
        if (extent != null) {
            extent.flush();
        }
        test.remove();
    }
}