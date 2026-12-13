package FTH.UI.Pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;

import FTH.UI.component.BasePage;
import FTH.UI.component.HeaderComponent;
import FTH.UI.component.MenuComponent;
import FTH.Utils.LoggerUtil;

public class InventoryPage extends BasePage{

    private HeaderComponent header;
    private MenuComponent menu;
    private static final Logger log = LoggerUtil.getLogger(InventoryPage.class);
    public InventoryPage(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver , this);
        header = new HeaderComponent(driver);
        menu = new MenuComponent(driver);
   
    }

    @FindBy(xpath="//*[@class='inventory_item_description']")
    List<WebElement> products ;

     @FindBy(xpath ="//*[@class='inventory_item_name ']")
    List<WebElement> productNames ;

    @FindBy(xpath="//*[@class='title' and text()='Products']")
    WebElement invetorytitle;

    @FindBy(className ="product_sort_container")
    WebElement drpDown;

    String addToCartBtn = ".//button[normalize-space()='Add to cart']";
    String productPriceTxt =".//div[@class='inventory_item_price']";
    String removeBtn = ".//button[normalize-space()='Remove']";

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

    public int getCartItemCount()
    {
        return Integer.parseInt(header.getCartItemCount());
    }

    public String getLogo()
    {
        return header.getLogoText();
    }

    public void clickMenu()
    {
        menu.openMenu();
    }

    public void clickMenuClose()
    {
        menu.closeMenu();
    }

    public void clickLogout()
    {
        menu.logout();
    }

    private WebElement getProduct(String productName)
    {
         String product = "//div[@class='inventory_item'][.//div[@class='inventory_item_name ' and normalize-space()='"
            + productName + "']]";

        List<WebElement> products = driver.findElements(By.xpath(product));
        if(products.isEmpty())
        {
            throw new IllegalStateException("Product not found");
        }
        return products.get(0);
    }

    public void addToCart(String productName)
    {
         WebElement product = getProduct(productName);
        List<WebElement> products = product.findElements(By.xpath(addToCartBtn));
        if(products.isEmpty())
        {
            throw new IllegalStateException("Add to cart button not found");
        }
        click(products.get(0));



    }

    public void removeProduct(String productName)
    {
        WebElement product = getProduct(productName);
        List<WebElement> products = product.findElements(By.xpath(removeBtn));
        if(products.isEmpty())
        {
            throw new IllegalStateException("Remove button not found");
        }
        click(products.get(0));

    }

     public String getProductPrice(String productName)
    {
        
        WebElement product = getProduct(productName);

        List<WebElement> products = product.findElements(By.xpath(productPriceTxt));
  
        if(products.isEmpty())
        {
            throw new IllegalStateException("product price not found");
        }
        return getText(products.get(0));
        


    }

     public Boolean isProductDisplayed(String productName)
    {
        String product = "//div[@class='inventory_item'][.//div[@class='inventory_item_name ' and normalize-space()='"
            + productName + "']]";
    
        List<WebElement> products = driver.findElements(By.xpath(product));
        if(products.isEmpty())
        {
            return false;
        }
        return isDisplayed(products.get(0));

    }

public void sortProductsBy(String option)
{
    selectByValue(drpDown,option);
}

public String getSelectedSortOption()	
{
   return getText(getSelectedOption(drpDown));
}




}
