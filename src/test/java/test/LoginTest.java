package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{

	@Test
	public void loginValidTest() {
		LoginPage loginPage = new LoginPage(driver);
		
		loginPage.enterUN("fabinsha13@gmail.com");
		loginPage.enterPW("sokratisfb");
		loginPage.clickLogin();
		
		System.out.println("Title: "+ driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Facebook");
	}
}
