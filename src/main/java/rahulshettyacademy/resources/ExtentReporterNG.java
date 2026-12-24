package rahulshettyacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	//Below function will create a report and return object out of it.
	//we have made the below function as static so that we can call this method in another class without creating the object of this class by simply using 
	//classname.method 
	public static ExtentReports getReportObject()
	{
	String path = System.getProperty("user.dir")+"//reports//index.html";
	ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	reporter.config().setReportName("Automation Test Results");
	reporter.config().setDocumentTitle("Test Results");
	
	ExtentReports extent = new ExtentReports();
	extent.attachReporter(reporter); //It will create a HTML extent report in the mentioned above path using the argument we have passed to it means the report name etc
	extent.setSystemInfo("Tester", "Shashank Kumar");
	//using the extent object we will create each and every entry to the report and for that we will use TestNG Listeners
	return extent;
	}
	

}
