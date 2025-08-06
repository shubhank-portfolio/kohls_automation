package com.kohls.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getReportInstance() {
        if (extent == null) {
            try {
                // Create /reports directory if it doesn't exist
                String reportDir = System.getProperty("user.dir") + "/reports";
                File dir = new File(reportDir);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                // Create ExtentSparkReporter with custom file name
                String reportPath = reportDir + "/KohlsReport.html";
                ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
                reporter.config().setReportName("Kohls Automation Report");
                reporter.config().setDocumentTitle("Kohls Test Results");

                extent = new ExtentReports();
                extent.attachReporter(reporter);
            } catch (Exception e) {
                System.out.println("Failed to initialize Extent Report: " + e.getMessage());
            }
        }
        return extent;
    }
}
