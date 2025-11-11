package automation.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Standalone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//new comments are added.
		String productName="ADIDAS ORIGINAL";
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		
		
		driver.findElement(By.id("userEmail")).sendKeys("rahulshettyexample@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("#Rahulshetty@1");
		driver.findElement(By.id("login")).click();
		WebDriverWait eWait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		eWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4")));
	List<WebElement> productsList=driver.findElements(By.cssSelector(".col-lg-4"));
	WebElement product=productsList.stream().filter(s->s.findElement(By.tagName("b")).getText()
			.equals(productName)).findFirst().orElse(null);
	
product.findElement(By.cssSelector(".card-body button:last-of-type")).click();


eWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//.ng-animating

eWait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

//cartSection

   List<WebElement> cartList = driver.findElements(By.cssSelector(".cartSection h3"));
  Boolean match= cartList.stream().anyMatch(c->c.getText().equalsIgnoreCase(productName));
   Assert.assertTrue(match);
   
   driver.findElement(By.cssSelector(".totalRow button")).click();
   
   Actions act =new Actions(driver);
   act.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india")
   .build().perform();
   
   eWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
   
   driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
   
   driver.findElement(By.cssSelector(".action__submit")).click();
   
  String mesg= driver.findElement(By.cssSelector(".hero-primary")).getText();
 Assert.assertTrue(mesg.equalsIgnoreCase("Thankyou for the order."));
 
 driver.close();
   }

}
