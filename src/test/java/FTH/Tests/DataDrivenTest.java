
package FTH.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import FTH.Config.ConfigManager;
import FTH.UI.Pages.LoginPage;
import FTH.Utils.TestDataProvider;
import FTH.Utils.TestDataProvider;

public class DataDrivenTest extends BaseTests{

    LoginPage logPageObj ;
    
    @Test(dataProvider="loginData" , dataProviderClass=TestDataProvider.class)
    public void validUser(String testcaseID ,String username, String password ,String expectedResult ) {

         logPageObj = new LoginPage(driver);
        System.out.println("This is "+ testcaseID);
        logPageObj.login(username , password);
        String actualValue = logPageObj.getCurrentUrl()
        .contains("inventory") ? "Pass" : "Fail";

        Assert.assertEquals(
        actualValue,
        expectedResult,
        "Login validation failed for: " + testcaseID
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
