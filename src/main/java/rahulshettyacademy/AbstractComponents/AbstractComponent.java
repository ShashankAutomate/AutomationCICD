package rahulshettyacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.OrdersPage;

public class AbstractComponent {

	WebDriver driver;
	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
	}
	@FindBy(css="[routerlink*='cart']")
	WebElement goToCart;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement goToOrders;
	
	
	public void waitForComponenttoLoad(By FindBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));//Explicit Wait
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	public void waitForWebElementtoLoad(WebElement FindBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));//Explicit Wait
		wait.until(ExpectedConditions.visibilityOf(FindBy));
	}
	
	public void waitForComponenttoDisappear(WebElement FindBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));//Explicit Wait
		wait.until(ExpectedConditions.invisibilityOf(FindBy));
	}
	public CartPage goToCartPage()
	{
		goToCart.click();
		CartPage cartpage = new CartPage(driver);
		return cartpage;
	}
	public OrdersPage goToOrdersPage()
	{
		goToOrders.click();
		OrdersPage orderspage = new OrdersPage(driver);
		return orderspage;
	}
	

	

}
