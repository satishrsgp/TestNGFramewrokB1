package org.Abc;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class MytestListeners extends Utilities implements ITestListener {

    public void onStart(ITestContext context) {
        Reporter.log("Test Execution started");
        System.out.println("Test Execution started");
    }

    //Called before a test method executed
    public void onTestStart(ITestResult result) {
        Reporter.log("Test started: " + result.getName());
        System.out.println("Test started: " + result.getName()); // Test method name
    }

    //called after a test method is sucess
    public void onTestSuccess(ITestResult result) {
        Reporter.log("Test Passed: " + result.getName());
        System.out.println("Test Passed: " + result.getName());
    }

    //called after a test fills
    public void onTestFailure(ITestResult result) {
        Reporter.log("Test Failed: " + result.getName());
        System.out.println("Test Failed: " + result.getName());
        // Code here to capture the screenshot
        Utilities utilities = new Utilities();
        utilities.getScreenShot();
    }

    //Called after a test is skipped
    public void onTestSkipped(ITestResult result) {
        Reporter.log("Test Skipped: " + result.getName());
        System.out.println("Test Skipped: " + result.getName());
    }

    // Called when all test execution completed
    public void onFinish(ITestContext context) {
        Reporter.log("Test Execution finished");
        System.out.println("Test Execution finished");

        // Code here to send the email
    }
}
