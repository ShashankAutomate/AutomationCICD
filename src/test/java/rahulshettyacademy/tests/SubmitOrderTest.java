package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrdersPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.pageobjects.VerificationPage;

public class SubmitOrderTest extends BaseTest{

	public String ProductName = "ZARA COAT 3";
	@Test(dataProvider = "getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws IOException
	{
		// TODO Auto-generated method stub
		//Code for Login Page
		ProductCatalogue productcatalogue = landingpage.loginApplication(input.get("username"), input.get("password"));
		//Code for ProductCatalogue Page
		List<WebElement> products = productcatalogue.getproductlist();
		productcatalogue.addProductToCart(input.get("product"));
		CartPage cartpage = productcatalogue.goToCartPage();
		//Code for cart page
		Boolean match = cartpage.verifyCartProduct(input.get("product"));
		Assert.assertTrue(match);//it will only accept true else it will fail
		CheckOutPage checkoutpage = cartpage.gotoCheckoutpage();
		//code for checkout page
		checkoutpage.addCountry("India");
		VerificationPage verificationPage = checkoutpage.placeOrder();
		//Code for last page confirmation page
		Boolean result = verificationPage.getOrderText();
		Assert.assertTrue(result);
		
		
	}
	@Test(dependsOnMethods = {"submitOrder"})
	public void orderHistoryTest()
	{
		ProductCatalogue productcatalogue = landingpage.loginApplication("shashanknewemail@gmail.com", "Digital@01");
		OrdersPage ordersPage = productcatalogue.goToOrdersPage();
		Boolean match = ordersPage.verifyOrderDisplay(ProductName);
		Assert.assertTrue(match);
	}
	
	@DataProvider //It is used to pass data to a particular test, below we are passing 2 sets of data for execution
	public Object[][] getData() throws IOException
	{
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		
	}
	
	
	
	//@DataProvider //It is used to pass data to a particular test, below we are passing 2 sets of data for execution
	//public Object[][] getData()
	//{
		//return new Object[][] {{"shashanknewemail@gmail.com","Digital@01", "ZARA COAT 3"}, {"shashanknewemail@gmail.com","Digital@01", "ADIDAS ORIGINAL"}};
		//above we are creating array of object type as it is parent class of all data types like int, String etc so it can store all data types.
	//}
	
	//@DataProvider //It is used to pass data to a particular test, below we are passing 2 sets of data for execution
	//public Object[][] getData()
	//{
		//HashMap<String, String> map = new HashMap<String, String>();
		//map.put("username", "shashanknewemail@gmail.com");
		//map.put("password", "Digital@01");
		//map.put("product", "ZARA COAT 3");
		
		//HashMap<String, String> map1 = new HashMap<String, String>();
		//map1.put("username", "shashanknewemail@gmail.com");
		//map1.put("password", "Digital@01");
		//map1.put("product", "ADIDAS ORIGINAL");
		
		//return new Object [][] {{map},{map1}};
	//}
	
	
	
	
	
	

}
