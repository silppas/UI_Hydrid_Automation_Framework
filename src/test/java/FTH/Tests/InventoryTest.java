package FTH.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;


import FTH.Config.ConfigManager;
import FTH.UI.Pages.InventoryPage;
import FTH.UI.Pages.LoginPage;
import FTH.UI.component.HeaderComponent;

public class InventoryTest extends BaseTests {
    
    protected InventoryPage inventoryPageObj;
    protected LoginPage loginPageObj;

    @Test
    public void testCartCount()
    {
        loginPageObj = new LoginPage(driver);
        inventoryPageObj = new InventoryPage(driver);
        loginPageObj.login(ConfigManager.getProperty("username"), ConfigManager.getProperty("password"));
        inventoryPageObj.getProduct("Sauce Labs Backpack");
        Assert.assertEquals(inventoryPageObj.getCartItemCount(), 1 ,"cart count missmatch");
    }
    @Test
    public void testMultiCartCount()
    {
        loginPageObj = new LoginPage(driver);
        inventoryPageObj = new InventoryPage(driver);
        loginPageObj.login(ConfigManager.getProperty("username"), ConfigManager.getProperty("password"));
        inventoryPageObj.getProduct("Sauce Labs Backpack");
        inventoryPageObj.getProduct("Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPageObj.getCartItemCount(), 2 ,"cart count missmatch");
    }

}
