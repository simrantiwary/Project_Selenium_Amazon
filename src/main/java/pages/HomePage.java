package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class HomePage {
    WebDriver driver;

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;
    
    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;
    
    public HomePage(WebDriver driver)
    {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
    
    public SearchResultsPage searchProduct(String product)
    {
		return new SearchResultsPage(driver);
    	
    }
}
