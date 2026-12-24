package rahulshettyacademy.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.Writable;

import rahulshettyacademy.resources.ExtentReporterNG;

//ITestListener is an interface which has predefined methods which we will use
public class Listeners extends BaseTest implements ITestListener{
	ExtentTest test;//this holds an entry for a particular test case in the report
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	@Override
	public void onTestStart(ITestResult result)// This method will be executed first before any test gets executed 
	//and ITestResult class holds info about the test case to be executed.
	{
		//this method will help us to provide a entry in the extent report before a particular test case is executed using the object of ExtentReports class and 
		//method called CreateTest
	    test = extent.createTest(result.getMethod().getMethodName()); // result.getMethod().getMethodName() - this will give the test case name to be executed.	
        extentTest.set(test);	//here ThreadLocal class will map test object with the unique thread id of the ErrorvalidationsTest
	}
	
	@Override
	public void onTestSuccess(ITestResult result)//If any test case gets passed immediately this method will get executed.
	{
		extentTest.get().log(Status.PASS, "Test case passed");//here ThreadLocal class will return the particular test object which is associated with unique thread id of the ErrorvalidationsTest
		//(which is trying to execute this method)
	}
	
	@Override
	public void onTestFailure(ITestResult result)//If any test case gets failed immediately this method will get executed.
	{
		extentTest.get().fail(result.getThrowable());//it will print the error message why the test case failed.
		//Then take a screen of the failure and attach it to the report	
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());//it is used to get life to driver under this method
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		String filePath = null;
		try {
			   filePath= getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block	
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
		//here 2 arguments are there, 1st is filePath and 2nd is the test case name
	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		
	}
	
	@Override
	public void onFinish(ITestContext context)//this is last test to run after all test execution before report is published.
	{
		extent.flush();
	}
	
	
	
	

}
