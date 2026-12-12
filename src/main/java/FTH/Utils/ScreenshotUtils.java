
package FTH.Utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import FTH.Driver.DriverFactory;

public final class ScreenshotUtils {

    // Prevents object creation.
    private ScreenshotUtils() {
    }

    // Captures screenshot of the current thread's browser.
    public static String takeScreenshot(String testName) {

        WebDriver driver = DriverFactory.getDriver();

        if (driver == null) {
            throw new IllegalStateException("WebDriver is not available");
        }

        // Generates a unique timestamp for the screenshot.
        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));

        // Removes special characters from the test name.
        String safeTestName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");

        // Defines the screenshot folder.
        Path screenshotDirectory = Paths.get("reports", "screenshots");

        try {
            // Creates the directory if it does not exist.
            Files.createDirectories(screenshotDirectory);

            // Defines the screenshot destination.
            Path destinationPath = screenshotDirectory.resolve(
                    safeTestName + "_" + timestamp + ".png");

            // Captures the browser screenshot.
            File sourceFile = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Copies the screenshot to the destination.
            Files.copy(sourceFile.toPath(), destinationPath);

            // Returns the absolute path for ExtentReports.
            return destinationPath.toAbsolutePath().toString();

        } catch (IOException e) {
            throw new RuntimeException("Screenshot capture failed", e);
        }
    }
}
