package com.automation.listeners;

import com.automation.utils.ScreenshotUtil;
import com.aventstack.extentreports.*;
import com.automation.utils.ExtentManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;

public class TestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
    ExtentReports extent = ExtentManager.getInstance();

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    private WebDriver getDriver(ITestResult result) {
        try {
            return (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getField("driver")
                    .get(result.getInstance());
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        Object[] data = result.getParameters();

        String testName;

        if (data != null && data.length >= 2) {
            testName = data[0] + " - " + data[1];
        } else if (result.getMethod().getDescription() != null
                && !result.getMethod().getDescription().isEmpty()) {
            testName = result.getMethod().getDescription();
        } else {
            testName = result.getMethod().getMethodName();
        }

        ExtentTest test = extent.createTest(testName);

        test.assignCategory(result.getTestClass().getRealClass().getSimpleName());

        test.info("Test started");

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getTest().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        getTest().fail(result.getThrowable());

        WebDriver driver = getDriver(result);

        if (driver != null) {

            String base64 = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);

            getTest().fail("Screenshot below",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());

        } else {
            getTest().info("Driver is null");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}