package Kalyanpageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
    
    WebDriver driver;

    // Constructor that initializes the driver and PageFactory
    public CartPage(WebDriver driver) {
    	super(driver);
        this.driver = driver;
        // Initialize the elements in this page object using PageFactory
        PageFactory.initElements(driver, this);
    }
   
    @FindBy(css=".cartSection h3")
    List<WebElement> cartProducts;   // pagefactor capture all the list of carproducts titles
    
    
    @FindBy(css=".totalRow button")
    WebElement checkoutEle; 
    
    
    //From that cartProductslist verify the productName is available or not
    public Boolean VerifyProductDisplay(String productName) {
    	Boolean match= cartProducts.stream().anyMatch(cartproduct ->cartproduct.getText().equalsIgnoreCase(productName));
        
       return match;
        
    }
    
    public CheckoutPage goToCheckout() {
    	checkoutEle.click();
    	return new CheckoutPage(driver);
    	
    	
    }
 
    
    
    

  
}
