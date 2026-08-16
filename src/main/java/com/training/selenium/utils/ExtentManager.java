package com.training.selenium.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Day 8: Extent Reports setup.
 * ExtentReports is shared (Singleton-style) across the whole suite via a
 * static instance; ExtentTest is kept per-thread so parallel TestNG
 * execution doesn't mix up log entries between tests.
 */
public class ExtentManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThreadLocal = new ThreadLocal<>();

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
            spark.config().setDocumentTitle("Selenium 4 Hybrid Framework - Test Report");
            spark.config().setReportName("UI Automation Regression Suite");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Environment", System.getProperty("env", "qa"));
            extent.setSystemInfo("Browser", "Chrome (headless=" + System.getProperty("headless", "true") + ")");
        }
        return extent;
    }

    public static void startTest(String testName) {
        ExtentTest test = getInstance().createTest(testName);
        testThreadLocal.set(test);
    }

    public static ExtentTest getTest() {
        return testThreadLocal.get();
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
