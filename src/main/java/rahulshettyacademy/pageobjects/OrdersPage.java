package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class OrdersPage extends AbstractComponent {
	
	WebDriver driver;
	
	public OrdersPage(WebDriver driver)
	{
		super(driver);//this is used to pass driver object to parent class 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory method is used to initiliaze the elements
	//driver.findElement(By.id("userEmail")).sendKeys("shashanknewemail@gmail.com");
	//driver.findElement(By.id("userPassword")).sendKeys("Digital@01");
	//driver.findElement(By.id("login")).click();
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> products;
	
	@FindBy(css=".totalRow button") //in cssSelector parent child traversing is used. .classname(parent) tagname(child)
	WebElement checkout;
	
	
	public Boolean verifyOrderDisplay(String ProductName)
	{
		Boolean match = products.stream().anyMatch(product->product.getText().equalsIgnoreCase(ProductName));
		//anyMatch function's return type is boolean
		return match;
		
	}
	
}
