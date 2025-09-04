package com.insurance.automation.reports;

import com.insurance.automation.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    // Utility method to take screenshot
    private void takeScreenshot(WebDriver driver, String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = "screenshots/" + testName + "_" + timestamp + ".png";
            File destination = new File(fileName);
            FileUtils.copyFile(source, destination);
            System.out.println("Screenshot saved: " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        // Can add logging if needed
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Can add logging if needed
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) testClass).getDriver(); // ✅ safe access
            if (driver != null) {
                takeScreenshot(driver, result.getName());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        // Can add logging if needed
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not used in this project
    }

    @Override
    public void onStart(ITestContext context) {
        // Can add logging if needed
    }

    @Override
    public void onFinish(ITestContext context) {
        // Can add logging if needed
    }
}
