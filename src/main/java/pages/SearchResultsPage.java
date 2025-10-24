package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import java.util.List;

public class SearchResultsPage {
    WebDriver driver;

    @FindBy(className = "a-section aok-relative s-image-fixed-height")
    
    private List<WebElement> searchResults;
    
    public SearchResultsPage(WebDriver driver)
    {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }
    
    public boolean isResultDisplayed()
    {
    	return !searchResults.isEmpty();
    }
    
    public ProductPage openFirstResult()
    {
    	
    	searchResults.get(0).findElement(By.cssSelector("h2 a"));
		return new ProductPage(driver);
    	
    }
}
