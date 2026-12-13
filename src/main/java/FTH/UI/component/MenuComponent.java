package FTH.UI.component;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;

import FTH.UI.Pages.LoginPage;
import FTH.Utils.LoggerUtil;

public class MenuComponent {

    private BasePage basePageObj;
    private static final Logger log = LoggerUtil.getLogger(MenuComponent.class);

    public MenuComponent(WebDriver driver)
    {
        basePageObj = new BasePage(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="react-burger-menu-btn")
    WebElement menuBtn;

    @FindBy(id="react-burger-cross-btn")
    WebElement closeBtn;

    @FindBy(xpath="//*[@data-test='logout-sidebar-link']")
    WebElement logoutBtn;

    public void openMenu()
    {
        basePageObj.click(menuBtn);
    }

    public void closeMenu()
    {
        basePageObj.click(closeBtn);
    }

    public void logout()
    {
        basePageObj.click(logoutBtn);
    }
    
}
