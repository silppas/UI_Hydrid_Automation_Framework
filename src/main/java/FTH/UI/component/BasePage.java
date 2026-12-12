
package FTH.UI.component;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import FTH.Driver.DriverFactory;

public class BasePage {

    
    protected WebDriver driver;
    protected WebDriverWait wait;

    // Initialize the current thread's WebDriver and explicit wait.
    public BasePage(WebDriver driver) {
          if (driver == null) {
        throw new IllegalArgumentException("WebDriver cannot be null");
    }
        this.driver = driver ;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Wait until the element is clickable before clicking.
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    // Wait until the element is visible before entering text.
    public void sendKeys(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).sendKeys(text);
    }

    // Retrieve the visible text of an element.
    public String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

    // Retrieve the specified attribute value.
    public String getAttribute(WebElement element, String attribute) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getAttribute(attribute);
    }

    // Check whether the element is displayed.
    public boolean isDisplayed(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    // Check whether the element is enabled.
    public boolean isEnabled(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isEnabled();
    }

    // Clear the existing text from an input field.
    public void clear(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
    }

    // Navigate to the specified URL.
    public void navigateTo(String url) {
        driver.navigate().to(url);
    }

    // Retrieve the current browser title.
    public String getTitle() {
        return driver.getTitle();
    }

    // Wait until the element becomes visible.
    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Wait until the element identified by the locator is clickable.
    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Retrieve the current browser URL.
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    

    
}
