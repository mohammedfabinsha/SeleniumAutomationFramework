package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.Log;

public class LoginPage {
	private WebDriver driver;
	
	@FindBy(id="_R_1h6kqsqppb6amH1_")
	WebElement usernameBox;
	
	@FindBy(id="_R_1hmkqsqppb6amH1_")
	WebElement passwordBox;
	
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div")
	WebElement loginButton;
	
	
//	private By usernameBox = By.id("_R_1h6kqsqppb6amH1_");
//	private By passwordBox = By.id("_R_1hmkqsqppb6amH1_");
//	private By loginButton = By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterUN(String username) {
		
		usernameBox.clear();
		usernameBox.sendKeys(username);
//		driver.findElement(usernameBox).sendKeys(username);
	}
	
	public void enterPW(String password) {
		passwordBox.sendKeys(password);
//		driver.findElement(passwordBox).sendKeys(password);
	}
	
	public void clickLogin() {
		Log.info("Clicking Login Button...");
		
		loginButton.click();
//		driver.findElement(loginButton).click();
	}
}
