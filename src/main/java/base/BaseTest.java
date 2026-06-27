package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import utils.ExtentReportManager;
import utils.Log;

public class BaseTest {
	protected WebDriver driver;
	protected static ExtentReports extent;
	protected static ExtentTest test;
	
	@BeforeSuite
	public void setupReport() {
		extent = ExtentReportManager.getReportInstance(); //our class and our function
	}
	
	@AfterSuite
	public void teardownReport() {
		extent.flush(); //To write all logs to file
	}
	
	@BeforeMethod
	public void setup() {
		Log.info("Starting the WebDriver...");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Log.info("Navigating to url...");
		driver.get("https://www.facebook.com/");
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
			String screenshotPath = ExtentReportManager.captureScreenshot(driver, "LoginFailure");
			test.fail("Test Failed.Screenshot attached.", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}
		
		
		if (driver != null) {
			Log.info("Closing browser...");
			driver.quit();
		}
	}
}
