package KalyanFramwork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Kalyanpageobjects.CartPage;
import Kalyanpageobjects.CheckoutPage;
import Kalyanpageobjects.ConfirmationPage;
import Kalyanpageobjects.LandingPage;
import Kalyanpageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.List;

public class EndtoEndTestPOM {

    public static void main(String[] args) throws InterruptedException{
    	
    	String ProductName ="IPHONE 13 PRO";
    
            // Let WebDriverManager handle ChromeDriver setup
            WebDriverManager.chromedriver().setup();  // Automatically handles driver setup

            // Initialize WebDriver
            WebDriver driver = new ChromeDriver();

            // Optional: Remove the minimize window line if unnecessary
           // driver.manage().window().minimize();

            // Implicit wait for elements to load
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
            driver.manage().window().maximize();
           
            // Launch URL
            //driver.get("https://rahulshettyacademy.com/client/");
            
            LandingPage landingpage = new LandingPage(driver);
//            driver.findElement(By.id("userEmail")).sendKeys("Anvi@gmail.com");
//            driver.findElement(By.id("userPassword")).sendKeys("Anvi@2810");
//            driver.findElement(By.id("login")).click();
            landingpage.goTo();
            ProductCatalogue productCatalogue= landingpage.loginApplication("Anvi@gmail.com","Anvi@2810");
            
            //ProductCatalogue productCatalogue = new ProductCatalogue(driver);
           
            List<WebElement> products= productCatalogue.getProductList();
            productCatalogue.addProductToCart(ProductName);
            
            CartPage cartPage = productCatalogue.goToCartPage();
            
           // CartPage cartPage = new CartPage(driver);
            Boolean match= cartPage.VerifyProductDisplay(ProductName);
            Assert.assertTrue(match);
            CheckoutPage checkoutPage =cartPage.goToCheckout();
            checkoutPage.selectCountry("India");
            
            ConfirmationPage confirmationPage=  checkoutPage.submitOrder();
            confirmationPage.getConfirmationMessage();
            
            String confirmationmsg= driver.findElement(By.cssSelector(".hero-primary")).getText();
            Assert.assertTrue(confirmationmsg.equalsIgnoreCase("ThankYOU FOR THE ORDER."));
           
            
         // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
//            
        //     List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
           // WebElement prod = products.stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
            
            //Driver is at prod  -- from here above given product related "Add to Cart" Button click 
           // prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
            
            
            
            
            // wait untill the toast message is display -- here we are watting the specific element so use webdriverwait explicit wait 
            //using ExplicitWait here
            //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
            
            
            //loading animated icon
           // wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
            
            
            
            // click on the Cart Button
          //  driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
            
            
            // capture all the items in the cart page
//            List<WebElement> cartproducts =driver.findElements(By.cssSelector(".cartSection h3"));
//            //validating cart page item with required items i.e which we have added to cart  -- if condition match it return true
//          Boolean match= cartproducts.stream().anyMatch(cartproduct ->cartproduct.getText().equalsIgnoreCase(ProductName));
//          
//          Assert.assertTrue(match);
//          
          
          // click on the checkout button 
          //driver.findElement(By.cssSelector(".totalRow button")).click();
          
          
          
          // using the mouse action --select the country
//          Actions a = new Actions(driver);
//          a.sendKeys(driver.findElement(By.cssSelector("[placeholder ='Select Country']")), "india").build().perform();
//          //after enter the ind will get the dropdown -- wait till the dropdown is visible then click on the india option
//          wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//          
//          driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
//          driver.findElement(By.cssSelector(".action__submit")).click();
          
         // String confirmationmsg= driver.findElement(By.cssSelector(".hero-primary")).getText();
          //Assert.assertTrue(confirmationmsg.equalsIgnoreCase("ThankYOU FOR THE ORDER."));
          
          
     
            

            
            
            
            
            
            
            
            

           
        }
    }

