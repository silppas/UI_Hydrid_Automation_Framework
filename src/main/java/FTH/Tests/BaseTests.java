
package FTH.Tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import FTH.Config.ConfigManager;
import FTH.Driver.DriverFactory;

public class BaseTests {

    // Creates an independent browser before every test method.
    @BeforeMethod
    public void setUp() {
        DriverFactory.createDriver();
    }

    // Opens the application using the configured base URL.
    public void launchUrl() {
        DriverFactory.getDriver()
                .get(ConfigManager.getProperty("base.url"));
    }

    // Closes the browser and cleans up the current thread.
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
