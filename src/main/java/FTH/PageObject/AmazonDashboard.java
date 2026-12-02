package FTH.PageObjectTH;

import java.sql.Driver;

public class AmazonDashboard{

    WebDriver driver ;

    public AmazonDashboard(WebDriver driver)
    {
        super(driver);
        this.driver = driver ; 
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//*[@name='site-search']")
    WebElement searchTxtbox;

    @FindBy(id="nav-search-submit-button")
    WebElement searchBtn;

    @FindBy(xpath="//*[contains(text(),'Samsung Galaxy S25 Ultra 5G AI Smartphone (Titanium Black, 12GB RAM, 256GB Storage)')]/ancestor::div[@class='puisg-col-inner']//div[@class='a-section puis-atcb-add-container']")
    WebElement addToCartBtn ;

    @FindBy(xpath="//*[@data-a-selector='decrement' and contains(@aria-label,'minimum')]")
    WebElement itemDeleteBtn;

    @FindBy(xpath="//*[@data-a-selector='increment' and contains(@aria-label,'Increase ')]")
    WebElement qtyIncreaseBtn ;




}