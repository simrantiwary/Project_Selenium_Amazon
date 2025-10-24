package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class ProductPage {
    WebDriver driver;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartButton;
    
    public ProductPage(WebDriver driver)
    {
    	PageFactory.initElements(driver, this);
    }
    
    public void addToCart()
    {
    	addToCartButton.click();
    }
}
