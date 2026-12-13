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
    public void testCartCount() throws Exception
    {
        loginPageObj = new LoginPage(driver);
        inventoryPageObj = new InventoryPage(driver);
        loginPageObj.login(ConfigManager.getProperty("username"), ConfigManager.getProperty("password"));
        inventoryPageObj.addToCart("Sauce Labs Backpack");
        inventoryPageObj.addToCart("Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPageObj.getCartItemCount(), 2 ,"cart count missmatch");
        inventoryPageObj.removeProduct("Sauce Labs Backpack");
         Assert.assertEquals(inventoryPageObj.getCartItemCount(), 1 ,"cart count missmatch");
        String expectedPrice = "$29.99";
        String actualPrice = inventoryPageObj.getProductPrice("Sauce Labs Backpack");
        Assert.assertEquals(expectedPrice,actualPrice , "Price Mismatch");
        Assert.assertTrue(inventoryPageObj.isProductDisplayed("Sauce Labs Backpack"), "Product not available");
        Assert.assertFalse(inventoryPageObj.isProductDisplayed("abcde dfff Backpack"), "product is present");
    }
   
}
