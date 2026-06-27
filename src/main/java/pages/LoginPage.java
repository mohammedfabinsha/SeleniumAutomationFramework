package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import utils.Log;

public class LoginPage {
	private WebDriver driver;
	
	private By usernameBox = By.id("_R_1h6kqsqppb6amH1_");
	private By passwordBox = By.id("_R_1hmkqsqppb6amH1_");
	private By loginButton = By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUN(String username) {
		driver.findElement(usernameBox).sendKeys(username);
	}
	
	public void enterPW(String password) {
		driver.findElement(passwordBox).sendKeys(password);
	}
	
	public void clickLogin() {
		Log.info("Clicking Login Button...");
		driver.findElement(loginButton).click();
	}
}
