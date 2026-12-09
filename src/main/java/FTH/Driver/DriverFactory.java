
package FTH.Driver;

import java.util.Locale;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import FTH.Config.ConfigManager;

public final class DriverFactory {

    // Stores a separate WebDriver instance for each execution thread.
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Prevents object creation because this class provides static utility methods.
    private DriverFactory() {
    }

    // Creates the configured browser and stores it in the current thread.
    public static WebDriver createDriver() {

        String browser = ConfigManager.getProperty("browser")
                .trim()
                .toLowerCase(Locale.ROOT);

        boolean headless = ConfigManager.getBooleanProperty("headless");

        WebDriver webDriver;

        switch (browser) {

            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }

                webDriver = new ChromeDriver(chromeOptions);
                break;

            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();

                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                }

                webDriver = new EdgeDriver(edgeOptions);
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }

                webDriver = new FirefoxDriver(firefoxOptions);
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }

        // Saves the browser instance for the current thread.
        driver.set(webDriver);

        return webDriver;
    }

    // Returns the WebDriver associated with the current thread.
    public static WebDriver getDriver() {

        WebDriver currentDriver = driver.get();

        if (currentDriver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized for the current thread");
        }

        return currentDriver;
    }

    // Closes the current thread's browser and removes its ThreadLocal value.
    public static void quitDriver() {

        WebDriver currentDriver = driver.get();

        try {
            if (currentDriver != null) {
                currentDriver.quit();
            }
        } finally {
            // Removes the current thread's WebDriver reference.
            driver.remove();
        }
    }
}
