
package FTH.Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import FTH.Utils.ExtentReportManager;
import FTH.Utils.ScreenshotUtils;

public class TestListener implements ITestListener {

    // Maintains a separate ExtentTest instance for each execution thread.
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Suite/Test Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Suite/Test Finished: " + context.getName());

        // Writes all collected test information into the HTML report.
        ExtentReportManager.getInstance().flush();
    }

    @Override
    public void onTestStart(ITestResult result) {

        // Creates a new test entry in the ExtentReports.
        ExtentTest test = ExtentReportManager.getInstance()
                .createTest(result.getMethod().getMethodName());

        // Stores the test entry against the current execution thread.
        extentTest.set(test);

        extentTest.get().log(Status.INFO, "Test execution started");

        System.out.println("Test Started: " + result.getName()
                + " | Thread ID: " + Thread.currentThread().getId());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        // Marks the current test as passed.
        extentTest.get().log(Status.PASS, "Test Passed");

        System.out.println("Test Passed: " + result.getName());
         
    try {
        // Captures screenshot of the failed test.
        String screenshotPath =
                ScreenshotUtils.takeScreenshot(result.getName());

        // Attaches screenshot to the ExtentReports entry.
        extentTest.get().addScreenCaptureFromPath(screenshotPath);

    } catch (Exception e) {

        // Records screenshot failure without hiding the original test failure.
        extentTest.get().log(Status.WARNING,
                "Screenshot could not be attached: " + e.getMessage());
    }

        extentTest.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        // Marks the current test as failed and records the failure reason.
        extentTest.get().log(Status.FAIL, result.getThrowable());

        System.out.println("Test Failed: " + result.getName());
        
    try {
        // Captures screenshot of the failed test.
        String screenshotPath =
                ScreenshotUtils.takeScreenshot(result.getName());

        // Attaches screenshot to the ExtentReports entry.
        extentTest.get().addScreenCaptureFromPath(screenshotPath);

    } catch (Exception e) {

        // Records screenshot failure without hiding the original test failure.
        extentTest.get().log(Status.WARNING,
                "Screenshot could not be attached: " + e.getMessage());
    }

        extentTest.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        // Marks the current test as skipped.
        extentTest.get().log(Status.SKIP, "Test Skipped");

        System.out.println("Test Skipped: " + result.getName());
        extentTest.remove();
    }
}
