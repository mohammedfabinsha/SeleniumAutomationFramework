package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.LoginPage;
import utils.ExtentReportManager;
import utils.Log;

public class LoginTest extends BaseTest {

	@Test
	public void loginValidTest() {

		Log.info("Starting LoginTest...");
		test = ExtentReportManager.createTest("login Test");

		test.info("Navigating to URL");
		LoginPage loginPage = new LoginPage(driver);

		Log.info("Adding credentials...");
		test.info("Adding credentials");
		loginPage.enterUN("fabinsha13@gmail.com");
		loginPage.enterPW("sokratisfb");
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
		loginPage.enterPW("sokratisfbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb");
		test.info("Click on Login Button");
		loginPage.clickLogin();

		System.out.println("Title: " + driver.getTitle());
		Log.info("Verifying Page Title...");
		test.info("Verifying page Title");

		Assert.assertEquals(driver.getTitle(), "Facebookk");
		test.pass("Login Successful");
	}
}
