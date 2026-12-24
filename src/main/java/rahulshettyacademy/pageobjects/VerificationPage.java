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

public class VerificationPage extends AbstractComponent {
	
	WebDriver driver;
	
	public VerificationPage(WebDriver driver)
	{
		super(driver);//this is used to pass driver object to parent class 
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory method is used to initiliaze the elements
	@FindBy(css = ".hero-primary")
	WebElement title;
	
	public boolean getOrderText()
	{
		String text = title.getText();
		return(text.equalsIgnoreCase("Thankyou for the order."));
		
	}
	
	
}
