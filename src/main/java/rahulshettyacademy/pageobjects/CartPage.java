package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);//this is used to pass driver object to parent class 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory method is used to initiliaze the elements
	//driver.findElement(By.id("userEmail")).sendKeys("shashanknewemail@gmail.com");
	//driver.findElement(By.id("userPassword")).sendKeys("Digital@01");
	//driver.findElement(By.id("login")).click();
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartproducts;
	
	@FindBy(css=".totalRow button") //in cssSelector parent child traversing is used. .classname(parent) tagname(child)
	WebElement checkout;
	
	
	public Boolean verifyCartProduct(String ProductName)
	{
		Boolean match = cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(ProductName));
		//anyMatch function's return type is boolean
		return match;
		
	}
	public CheckOutPage gotoCheckoutpage()
	{
		checkout.click();
		CheckOutPage checkoutpage = new CheckOutPage(driver);
		return checkoutpage;
	}
}
