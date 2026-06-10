package com.opencart.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.opencart.utilites.ExtentManager;
import com.opencart.utilites.ScreenshotUtil;

public class TestListener
implements ITestListener {

    ExtentReports extent =
            ExtentManager.getExtentReport();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test =
        extent.createTest(
        result.getName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        String path =
        ScreenshotUtil.captureScreenshot(
        result.getName());

        test.fail(result.getThrowable());

        test.addScreenCaptureFromPath(path);
    }

    @Override
    public void onFinish(
            org.testng.ITestContext context) {

        extent.flush();
    }
}