package Kalyanpageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
    
    WebDriver driver;

    // Constructor that initializes the driver and PageFactory
    public ProductCatalogue(WebDriver driver) {
    	super(driver);
        this.driver = driver;
        // Initialize the elements in this page object using PageFactory
        PageFactory.initElements(driver, this);
    }
    

   @FindBy(css=".mb-3")
   List<WebElement> products;
   
   
   @FindBy(css=".ng-animating")
   WebElement spinner;
   
   
  
   
   By productBy=By.cssSelector(".mb-3");
   By addToCart = By.cssSelector(".card-body button:last-of-type");
   By toastMessage = By.cssSelector("#toast-container");
   
  
    
   
   //return all the products in the product catalog page
   public  List<WebElement> getProductList() {
	   
	   WaitForElementToAppear(productBy); // it is expecting the By element
	   return products;
	   
   }
   
   // find the required product name matches in the list --- that particular webement retrive into one variable
   
   public WebElement getProductByName(String productName) {
       WebElement prod = getProductList().stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
       return prod;
   
   }
    
   
   // add product to cart
   
   public void addProductToCart(String productName) throws InterruptedException {
	   WebElement prod =getProductByName(productName);
       prod.findElement(addToCart).click();
       WaitForElementToAppear(toastMessage); // from abstractcomponent class
       WaitForElementToDissapear(spinner);  // from abstractcomponent class  
       
       
	   
   }
   
  
   
   
   
    

  
}
