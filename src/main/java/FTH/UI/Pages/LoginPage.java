package FTH.UI.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import FTH.UI.component.BasePage;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="user-name")
    WebElement userName;

    
    @FindBy(id="password")
    WebElement password;

    
    @FindBy(id="login-button")
    WebElement loginBtn;

    @FindBy(xpath="//*[@role='alert']")
    WebElement errMsg;

    public void login(String user_name , String pass_word)
    {
        waitForVisibility(userName);
        clear(userName);
        sendKeys(userName , user_name);
        clear(password);
        sendKeys(password , pass_word);
        click(loginBtn);

    }
    
    public String getAlert()
    {
        return getText(errMsg);
    }
}
