package KalyanFramwork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class testDemo {

	public static void main(String[] args) throws InterruptedException {
		   WebDriverManager.chromedriver().setup();
		   WebDriver driver = new ChromeDriver();
		   driver.manage().window().minimize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		   
		   driver.get("https://rahulshettyacademy.com/client/");
		   Thread.sleep(5000);
		   System.out.println("launch app successfully");
    }
}
