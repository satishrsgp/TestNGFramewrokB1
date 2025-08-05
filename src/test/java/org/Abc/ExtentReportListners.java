package org.Abc;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListners implements ITestListener {

    public ExtentSparkReporter sparkReporter; // This is used for Setting themes to the UI report
    public ExtentReports extentReports; // It will add system details to the report
    public ExtentTest extentTest; // It will create an entries for a test and its status

    public void onStart(ITestContext context) {
        sparkReporter = new ExtentSparkReporter("Report/ExtentReport.html");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setReportName("Regression testing");
        sparkReporter.config().setDocumentTitle("Automation Report");

        extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);

        extentReports.setSystemInfo("Computer name","local laptop");
        extentReports.setSystemInfo("Environment","QA");
        extentReports.setSystemInfo("Tester name","Satish");
        extentReports.setSystemInfo("os","Windows");
        extentReports.setSystemInfo("Browser","Chrome");
        extentReports.setSystemInfo("Agile team","ABC");
    }

    public void onTestSuccess(ITestResult result) {
        extentTest = extentReports.createTest(result.getName());
        extentTest.log(Status.PASS,"Test case passed :"+result.getName());
    }

    public void onTestFailure(ITestResult result) {
        extentTest = extentReports.createTest(result.getName());
        extentTest.log(Status.FAIL,"Test case Failed :"+result.getName());
    }

    public void onTestSkipped(ITestResult result) {
        extentTest = extentReports.createTest(result.getName());
        extentTest.log(Status.SKIP,"Test case Skipped :"+result.getName());
    }

    public void onFinish(ITestContext context) {
        extentReports.flush(); // This will write all your test text to the report
    }







}
