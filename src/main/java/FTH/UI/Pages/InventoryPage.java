package FTH.UI.Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import FTH.UI.component.BasePage;
import FTH.UI.component.HeaderComponent;

public class InventoryPage extends BasePage{

    private HeaderComponent header;
    public InventoryPage(WebDriver driver)
    {
        super(driver);
        header = new HeaderComponent(driver);
        PageFactory.initElements(driver , this);
    }

    @FindBy(xpath="//*[@class='inventory_item_description']")
    List<WebElement> products ;

     @FindBy(xpath ="//*[@class='inventory_item_name ']")
    List<WebElement> productNames ;

    @FindBy(xpath="//*[@class='title' and text()='Products']")
    WebElement invetorytitle;

   public String getPageTitle()
    {
            return getTitle();
    }

   public int getProductCount()	
    {
        wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
        return productNames.size();
    }

    public boolean isInventoryDisplayed()	
    {
        return isDisplayed(invetorytitle);
    }

    public List<String> getProductNames()
    {
        ArrayList<String> productName = new ArrayList<>();
        for(WebElement prod : productNames)
        {
            productName.add(getText(prod));
        }

        return productName;

    }

    public void clickCartBtn()
    {
        header.clickCart();
    }

    public void clickMenu()
    {
        header.clickMenu();
    }

    public int getCartItemCount()
    {
        return Integer.parseInt(header.getCartItemCount());
    }

    public void getProduct(String productName)
    {
        String product = "//*[contains(text(),'"+productName+"')]/ancestor::div[@class='inventory_item_label']/following-sibling::div//button";
         WebElement productCart = driver.findElement(By.xpath(product));
         click(productCart);

    }
}
