
package FTH.UI.component;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;

import FTH.Driver.DriverFactory;
import FTH.UI.Pages.LoginPage;
import FTH.Utils.LoggerUtil;

public class BasePage {

    
    protected WebDriver driver;
    protected WebDriverWait wait;
    private static final Logger log = LoggerUtil.getLogger(BasePage.class);
 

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
        log.info("Element CLicked Successfully");
    }

    // Wait until the element is visible before entering text.
    public void sendKeys(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).sendKeys(text);
        log.info("Text entered successfully");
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
        log.info("Element visible");
    }

    // Navigate to the specified URL.
    public void navigateTo(String url) {
        driver.navigate().to(url);
        log.info(("Navigated to specified URL"));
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

    public void selectByVisibleText(WebElement dropdown , String text)
    {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        dropDown.selectByVisibleText(text);
        
    }
    public void selectByIndex(WebElement dropdown , int index)
    {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        dropDown.selectByIndex(index);
        
    }
     public void selectByValue(WebElement dropdown , String value)
    {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        dropDown.selectByValue(value);
        
    }

    public void selectCustomDropdown (List<WebElement> dropDown, String value)
    {
        if(dropDown.isEmpty())
        {
            return;
        }
        
        for( WebElement dropVal : dropDown)
        {
            if(getText(dropVal).equalsIgnoreCase(value))
            {
                click(dropVal);
            }
        }
    }
    
    public List<WebElement> getallSelectedOption(WebElement dropdown)
    {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        return dropDown.getAllSelectedOptions();
    }

    public WebElement getSelectedOption(WebElement dropdown)
    {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        return dropDown.getFirstSelectedOption();
    }

   public List<WebElement> getAllOptions(WebElement dropdown)
   {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        return dropDown.getOptions();
   }

   public boolean isOptionAvailable(WebElement dropdown , String value)
   {
        waitForVisibility(dropdown);
        Select dropDown = new Select(dropdown);
        List<WebElement> options = getAllOptions(dropdown);
        for(WebElement option : options)
        {
            if(getText(option).equalsIgnoreCase(value))
            {
                return true;
            }
           
        }
         return false ;
   }
}
