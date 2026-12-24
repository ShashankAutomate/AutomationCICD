package rahulshettyacademy.tests;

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

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String ProductName="ZARA COAT 3";
		WebDriverManager.chromedriver().setup();//It will automatically download chrome driver as per the chrome version
		WebDriver driver= new ChromeDriver();//Creating object of ChromeDriver Class
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//Implicit Wait
		
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().maximize();
		driver.findElement(By.id("userEmail")).sendKeys("shashanknewemail@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Digital@01");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));//Explicit Wait
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products= driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
		//Above function filter will return WebElement
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartproducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(ProductName));
		//anyMatch function's return type is boolean
		Assert.assertTrue(match);//it will only accept true else it will fail
		driver.findElement(By.cssSelector(".totalRow button")).click();//in cssSelector parent child traversing is used. .classname(parent) tagname(child)
		
		Actions a = new Actions(driver); //Actions class is used here
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click(); // "//button[contains(@class,'ta-item')])[2]" or ".ta-results button:nth-of-type(2)"
		
		driver.findElement(By.cssSelector(".action__submit")).click();
		String text = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Boolean result = text.equalsIgnoreCase("Thankyou for the order.");
		Assert.assertTrue(result);
		
		driver.close();
	
		
		
		

	}

}
