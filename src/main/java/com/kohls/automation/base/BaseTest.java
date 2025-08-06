package com.kohls.automation.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.kohls.automation.utils.ExtentReportManager;
import com.kohls.automation.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports report;
    protected ExtentTest logger;

    @BeforeSuite(alwaysRun = true)
    public void setupReport() {
        report = ExtentReportManager.getReportInstance();
    }

    @BeforeMethod(alwaysRun = true)
    public void setup(Method method) {
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get("https://www.kohls.com/");
        logger = report.createTest(method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                logger.fail(result.getThrowable());
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                logger.pass("Test passed");
            } else if (result.getStatus() == ITestResult.SKIP) {
                logger.skip("Test skipped: " + result.getThrowable());
            }
        } catch (Exception e) {
            System.out.println("Logging to ExtentReport failed: " + e.getMessage());
        } finally {
            DriverManager.quitDriver();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void flushReport() {
        if (report != null) {
            report.flush();
        }
    }
}
