package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landingpage;
	public WebDriver initializeDriver() throws IOException
	{
		
		//while designing framework, we should be able to run the code in any browser we want, for that we will create a global properties file, using
		//properties class of java we will be able to read that file, in that whatever browser we define code will run in that browser.
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\resources\\GlobalData.properties");
		//above path is global properties file path
		prop.load(fis);//load function will help us parse the properties file and read the initialization we did in the Global properties file
		//load function is expecting argument as input stream so used the File INput Stream class to convert the properties path to input stream
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");//this is how we will fetch the value/property of browser from global properties file
		
		if(browserName.contains("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();//It will automatically download chrome driver as per the chrome version
			if(browserName.contains("headless"))
			{
			options.addArguments("headless");//it will help doing the execution in headless mode
			options.addArguments("--window-size=1920,1080");
			}
		    
		    driver= new ChromeDriver(options);//Creating object of ChromeDriver Class
		   // driver.manage().window().setSize(new Dimension(1920,1080));;//full screen
		
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			//firefox
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			System.setProperty( "webdriver.edge.driver", "C:\\Drivers\\msedgedriver.exe");
	        driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//Implicit Wait
		driver.manage().window().maximize();
		return driver;
	}
	
	public List<HashMap<String, String>>  getJsonDataToMap(String filePath) throws IOException
	{
		//Read Json to String
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		//1st Argument is the path of the Json file
		//2nd Argument is the encoding format we are trying to write the string.
	    //String to Hashmap - jackson databind (we will add this dependency in pom.xml)
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		//1st argument is the string content which we want to convert it to HashMap
		//2nd Argument is how we want to convert it, it will create a list of 2 Hashmaps as we have provided set of data in the JSON file
		return data;
		
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;//driver needs to typecase as Takesscreenshot
		File source = ts.getScreenshotAs(OutputType.FILE);// output type is file.
		File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(source, file); //We need to pass the object of the source and destination 
		return(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		//It returns the local destination path of the file.	
	}
	
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		driver = initializeDriver();
		landingpage = new LandingPage(driver);
		landingpage.goTo();
		return landingpage;
		
	}
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		driver.close();
	}
	

}
