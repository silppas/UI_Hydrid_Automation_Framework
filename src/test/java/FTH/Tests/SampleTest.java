
package FTH.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import FTH.Config.ConfigManager;
import FTH.UI.Pages.LoginPage;

public class SampleTest extends BaseTests{
    
    LoginPage logPageObj ;


    @Test
    public void validUser() {

        logPageObj = new LoginPage(driver);

        logPageObj.login(
            ConfigManager.getProperty("username"),
            ConfigManager.getProperty("password")
        );

        Assert.assertTrue(
            logPageObj.getCurrentUrl().contains("inventory"),
            "Valid login failed"
        );
    }

    @Test
    public void invalidUser() {

         logPageObj = new LoginPage(driver);

        logPageObj.login("invalid_user", "wrong_password");

        Assert.assertEquals(
            logPageObj.getAlert(),"Epic sadface: Username and password do not match any user in this service",
            "Invalid login should remain on the login page"
        );
    }
}
