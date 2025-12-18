package Kalyanpageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{

	  WebDriver driver;

	    // Constructor that initializes the driver and PageFactory
	    public ConfirmationPage(WebDriver driver) {
	    	super(driver);
	        this.driver = driver;
	        // Initialize the elements in this page object using PageFactory
	        PageFactory.initElements(driver, this);
	    }
	    
	    
	    @FindBy(css = ".hero-primary")
	    WebElement confirmationMessage;
	    
	    //Action Method
	    
	    public String getConfirmationMessage()
	{
	    	return confirmationMessage.getText();
	    	
	    }
	    

}
