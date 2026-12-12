
package FTH.Tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import FTH.Config.ConfigManager;
import FTH.Driver.DriverFactory;

public class BaseTests {


    protected WebDriver driver ; 
    // Creates an independent browser before every test method.
    @BeforeMethod
    public void setUp() {
       driver = DriverFactory.createDriver();
        launchUrl();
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
