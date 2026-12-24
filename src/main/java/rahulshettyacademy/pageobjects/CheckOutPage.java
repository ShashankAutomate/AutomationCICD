package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);//this is used to pass driver object to parent class 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory method is used to initiliaze the elements
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement fillCountry;
	
	@FindBy(css=".ta-item:nth-of-type(2)") // "//button[contains(@class,'ta-item')])[2]" or ".ta-results button:nth-of-type(2)"
	WebElement selectCountry;
	
	@FindBy(css=".action__submit")
	WebElement placeorder;
	
	
	By CountryList = By.cssSelector(".ta-results");
	
	public void addCountry(String country)
	{
	Actions a = new Actions(driver); //Actions class is used here
	a.sendKeys(fillCountry, country).build().perform();
	waitForComponenttoLoad(CountryList);
	selectCountry.click();
	}
	
	public VerificationPage placeOrder()
	{
		placeorder.click();
		return new VerificationPage(driver);
	}
	
	
}
