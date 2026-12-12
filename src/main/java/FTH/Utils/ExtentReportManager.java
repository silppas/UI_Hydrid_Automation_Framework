package FTH.Utils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentReportManager {

    // Stores the single report instance shared by test executions.
    private static ExtentReports extentReports;

    // Private constructor prevents object creation.
    private ExtentReportManager() {
    }

    // Initializes and returns the ExtentReports instance.
    public static synchronized ExtentReports getInstance() {

        if (extentReports == null) {

            // Defines the HTML report location.
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            // Creates the main reporting instance.
            extentReports = new ExtentReports();

            // Connects the HTML reporter to ExtentReports.
            extentReports.attachReporter(sparkReporter);

            // Adds report information.
            extentReports.setSystemInfo("Project", "Hybrid Automation Framework");
            extentReports.setSystemInfo("Framework", "Selenium + TestNG");
            extentReports.setSystemInfo("Environment", "QA");
        }

        return extentReports;
    }
}