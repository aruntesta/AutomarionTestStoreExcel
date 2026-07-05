package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.GenericUtils;

public class LoginPage {
	public WebDriver driver;
	public GenericUtils genericUtils;


	public LoginPage(WebDriver driver, GenericUtils genericUtils) {
		this.driver = driver;
		this.genericUtils = genericUtils;
	}
	
	// Locators
	
	private By userName = By.cssSelector("input#loginFrm_loginname");
	private By password = By.cssSelector("input#loginFrm_password");
	private By loginBtn = By.cssSelector("button[title='Login']");
	
	
	//Actions
	
	public void enterUsername(String usrName) {
		driver.findElement(userName).sendKeys(usrName);
	}
	
	public void enterPassword (String pswd) {
		driver.findElement(password).sendKeys(pswd);
	}
	
	public void clickLoginBtn() {
		driver.findElement(loginBtn).click();
	}

}
