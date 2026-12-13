package FTH.UI.component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;

import FTH.UI.Pages.LoginPage;
import FTH.Utils.LoggerUtil;

public class HeaderComponent {

    private BasePage basePageObj;
    private static final Logger log = LoggerUtil.getLogger(HeaderComponent.class);
    public HeaderComponent(WebDriver driver)
    {
        basePageObj = new BasePage(driver);
        PageFactory.initElements(driver, this);

    }

    @FindBy(className="shopping_cart_link")
    WebElement cart;


    @FindBy(className="shopping_cart_badge")
    WebElement cartCount;

    @FindBy(className="app_logo")
    WebElement logo;

    public void clickCart()
    {
        basePageObj.click(cart);
    }
   
    public String getCartItemCount()
    {
        basePageObj.waitForVisibility(cartCount);
        return basePageObj.getText(cartCount);

    }
    public String getLogoText()
    {
        return basePageObj.getText(logo);
    }
    
}
