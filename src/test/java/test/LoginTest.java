package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.LoginPage;
import utils.ExcelUtils;
import utils.ExtentReportManager;
import utils.Log;

public class LoginTest extends BaseTest {
	
	@DataProvider(name="LoginData")
	public Object[][] getLoginData() throws IOException{
		
		String filePath = System.getProperty("user.dir")+"/TestData.xlsx";
		ExcelUtils.loadExcel(filePath, "sheet1");
		int rowCount = ExcelUtils.getRowCount();
		Object[][] data = new Object[rowCount-1][2];
		
		for(int i=1; i<rowCount; i++) {
			data[i-1][0] = ExcelUtils.getCellData(i, 0);
			data[i-1][1] = ExcelUtils.getCellData(i, 1);
		}
		ExcelUtils.closeExcel();
		return data;
	}
	

	@Test(dataProvider = "LoginData")
	public void loginValidTest(String username, String password) {

		Log.info("Starting LoginTest...");
		test = ExtentReportManager.createTest("login Test");

		test.info("Navigating to URL");
		LoginPage loginPage = new LoginPage(driver);

		Log.info("Adding credentials...");
		test.info("Adding credentials");
		loginPage.enterUN(username);
		loginPage.enterPW(password);
		test.info("Click on Login Button");
		loginPage.clickLogin();

		System.out.println("Title: " + driver.getTitle());
		Log.info("Verifying Page Title...");
		test.info("Verifying page Title");

		Assert.assertEquals(driver.getTitle(), "Facebook");
		test.pass("Login Successful");
	}

	@Test
	public void loginTestInvalidCredentials() {

		Log.info("Starting LoginTest...");
		test = ExtentReportManager.createTest("Invalid login Test");

		test.info("Navigating to URL");
		LoginPage loginPage = new LoginPage(driver);

		Log.info("Adding credentials...");
		test.info("Adding credentials");
		loginPage.enterUN("fabinsha13333333333333333333333333@gmail.com");
		loginPage.enterPW("xxxxxxxx");
		test.info("Click on Login Button");
		loginPage.clickLogin();

		System.out.println("Title: " + driver.getTitle());
		Log.info("Verifying Page Title...");
		test.info("Verifying page Title");

		Assert.assertEquals(driver.getTitle(), "Facebookk");
		test.pass("Login Successful");
	}
}
