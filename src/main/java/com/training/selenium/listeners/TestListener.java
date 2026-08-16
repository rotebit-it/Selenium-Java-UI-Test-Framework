package com.training.selenium.listeners;

import com.aventstack.extentreports.Status;
import com.training.selenium.utils.DriverManager;
import com.training.selenium.utils.ExtentManager;
import com.training.selenium.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;

/**
 * Day 4: TestNG Listener - hooks into the test lifecycle without touching
 * a single test method.
 * Day 8: On every failure, automatically captures a screenshot and attaches
 * it to BOTH the Extent report and the Allure report, and logs pass/skip
 * status for every test into Extent.
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.startTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentManager.getTest().log(Status.FAIL, "Test failed: " + result.getThrowable());

        if (DriverManager.getDriver() != null) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(DriverManager.getDriver(), testName);
            if (screenshotPath != null) {
                try {
                    ExtentManager.getTest().addScreenCaptureFromPath(screenshotPath);
                } catch (Exception ignored) {
                    // report continues even if the image can't be embedded
                }

                // Day 8: same screenshot also attached to the Allure report
                try {
                    Allure.addAttachment(
                            testName + "-failure-screenshot",
                            new ByteArrayInputStream(Files.readAllBytes(java.nio.file.Paths.get(screenshotPath)))
                    );
                } catch (Exception ignored) {
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.getTest().log(Status.SKIP, "Test skipped: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
}
