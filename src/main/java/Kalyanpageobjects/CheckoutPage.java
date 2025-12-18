package Kalyanpageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	  WebDriver driver;

	    // Constructor that initializes the driver and PageFactory
	    public CheckoutPage(WebDriver driver) {
	    	super(driver);
	        this.driver = driver;
	        // Initialize the elements in this page object using PageFactory
	        PageFactory.initElements(driver, this);
	    }



//initializing the elements
//WebElement for selecting the country
@FindBy(css = "[placeholder ='Select Country']")
WebElement country;


@FindBy(css = ".action__submit")
WebElement submit;

//select the india from dropdown
@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
WebElement selectCountry;


By results = By.cssSelector(".ta-results");


//selectcontry actions

public void selectCountry(String countryName)
{
	 Actions a = new Actions(driver);
     a.sendKeys(country, countryName).build().perform();
     //after enter the ind will get the dropdown -- wait till the dropdown is visible then click on the india option
     WaitForElementToAppear(results);
     
     selectCountry.click();
}

public ConfirmationPage submitOrder()
{
	submit.click();
	return new ConfirmationPage(driver);
	
}

}
