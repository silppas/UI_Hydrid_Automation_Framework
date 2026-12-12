package FTH.UI.component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HeaderComponent extends BasePage{

    public HeaderComponent(WebDriver driver)
    {
        super(driver);
        PageFactory.initElements(driver, this);

    }

    @FindBy(className="shopping_cart_link")
    WebElement cart;

    @FindBy(id="react-burger-menu-btn")
    WebElement menu;

    @FindBy(className="shopping_cart_badge")
    WebElement cartCount;

    public void clickCart()
    {
        click(cart);
    }
    public void clickMenu()
    {
        click(menu);

    }
    public String getCartItemCount()
    {
        waitForVisibility(cartCount);
        return getText(cartCount);

    }
    
}
