package Kalyanpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
    
    WebDriver driver;

    // Constructor that initializes the driver and PageFactory
    public LandingPage(WebDriver driver) {
    	super(driver);
        this.driver = driver;
        // Initialize the elements in this page object using PageFactory
        PageFactory.initElements(driver, this);
    }
    
    //WebElement userEmails = driver.findElement(By.id("userEmail"));

    // Using @FindBy annotation to locate the userEmail element
    @FindBy(id = "userEmail")
    WebElement userEmail;
    
    @FindBy(id = "userPassword")
    WebElement passwordEle;
    
    @FindBy(id = "login")
    WebElement submit;
    
    public ProductCatalogue loginApplication(String email,String password) {
    	userEmail.sendKeys(email);
    	passwordEle.sendKeys(password);
    	submit.click();
    	 ProductCatalogue productCatalogue = new ProductCatalogue(driver);
    	 return productCatalogue;
    	
    }
    
    public void goTo() {
        driver.get("https://rahulshettyacademy.com/client/");
    	
    }
    
    
    

  
}
