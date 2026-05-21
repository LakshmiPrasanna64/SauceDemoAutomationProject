package com.mlp.AutomationProjectStructure.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import com.mlp.AutomationProjectStructure.base.BaseTest;
import com.mlp.AutomationProjectStructure.utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    private static final Logger logger =
            LogManager.getLogger(TestListener.class);

    private static ExtentReports extent;

    private static ExtentTest test;

    private static boolean validLoginScreenshotTaken = false;

    private static boolean invalidLoginScreenshotTaken = false;

    @Override
    public void onStart(ITestContext context) {

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter(
                        "reports/ExtentReport.html");

        sparkReporter.config()
                .setReportName(
                        "Automation Project Report");

        sparkReporter.config()
                .setDocumentTitle(
                        "Test Execution Report");

        extent =
                new ExtentReports();

        extent.attachReporter(
                sparkReporter);

        logger.info(
                "========== TEST EXECUTION STARTED ==========");
    }

    @Override
    public void onTestStart(ITestResult result) {

        test =
                extent.createTest(
                        result.getName());

        logger.info(
                "TEST STARTED : "
                + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        logger.info(
                "TEST PASSED : "
                + result.getName());

        Object currentClass =
                result.getInstance();

        WebDriver driver =
                ((BaseTest) currentClass)
                .getDriver();

        String methodName =
                result.getName();

        Object[] parameters =
                result.getParameters();

        

        if(methodName.equals("verifyLogin")) {

            String expectedResult =
                    parameters[2].toString();

            

            if(expectedResult.equalsIgnoreCase("valid")
                    && !validLoginScreenshotTaken) {

                String screenshotPath =
                        ScreenshotUtils.captureScreenshot(
                                driver,
                                "ValidLoginTest");

                test.pass("TEST PASSED")
                    .addScreenCaptureFromPath(
                            screenshotPath);

                validLoginScreenshotTaken = true;
            }

            /*
             * INVALID LOGIN
             */

            else if(expectedResult.equalsIgnoreCase("invalid")
                    && !invalidLoginScreenshotTaken) {

                String screenshotPath =
                        ScreenshotUtils.captureScreenshot(
                                driver,
                                "InvalidLoginTest");

                test.pass("TEST PASSED")
                    .addScreenCaptureFromPath(
                            screenshotPath);

                invalidLoginScreenshotTaken = true;
            }

            else {

                test.pass("TEST PASSED");
            }
        }

        

        else if(methodName.equals("verifyProductPage")) {

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(
                            driver,
                            "ProductPageValidation");

            test.pass("TEST PASSED")
                .addScreenCaptureFromPath(
                        screenshotPath);
        }

        

        else if(methodName.equals("verifyCartPage")) {

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(
                            driver,
                            "CartPageValidation");

            test.pass("TEST PASSED")
                .addScreenCaptureFromPath(
                        screenshotPath);
        }

        else {

            test.pass("TEST PASSED");
        }

        logger.info(
                "Screenshot Attached");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        logger.error(
                "TEST FAILED : "
                + result.getName());

        Object currentClass =
                result.getInstance();

        WebDriver driver =
                ((BaseTest) currentClass)
                .getDriver();

        String screenshotPath =
                ScreenshotUtils.captureScreenshot(
                        driver,
                        "FailedTest");

        test.fail(
                result.getThrowable())
            .addScreenCaptureFromPath(
                    screenshotPath);

        logger.info(
                "Failure Screenshot Attached");
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        logger.warn(
                "TEST SKIPPED : "
                + result.getName());

        test.skip(
                "TEST SKIPPED");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        logger.info(
                "========== EXTENT REPORT GENERATED ==========");
    }
}