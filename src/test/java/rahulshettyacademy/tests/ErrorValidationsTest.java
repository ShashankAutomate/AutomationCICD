package rahulshettyacademy.tests;

import java.io.IOException;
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
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.pageobjects.VerificationPage;

public class ErrorValidationsTest extends BaseTest{

	@Test(groups = {"ErrorHandeling"}, retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException
	{
		// TODO Auto-generated method stub
		//String ProductName = "ZARA COAT 3";
		//Code for Login Page
		landingpage.loginApplication("shashanknemail@gmail.com", "Digital@01");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());//here or has been to fail the test		
	}
	
	@Test
	public void productErrorValidation()
	{
	String ProductName = "ZARA COAT 3";
	ProductCatalogue productcatalogue = landingpage.loginApplication("shashanknewemail@gmail.com", "Digital@01");
	List<WebElement> products = productcatalogue.getproductlist();
	productcatalogue.addProductToCart(ProductName);
	CartPage cartpage = productcatalogue.goToCartPage();
	Boolean match = cartpage.verifyCartProduct("ZARA COAT 33");
	Assert.assertFalse(match);
	}

}
