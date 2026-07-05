package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.GenericUtils;

public class OrderHistoryPage {
	public WebDriver driver;
	public GenericUtils genericUtils;
	
	public OrderHistoryPage(WebDriver driver, GenericUtils genericUtils) {
		this.driver = driver;	
		this.genericUtils= genericUtils;
	}
	
	//Locators
	private By orderHistoryPageHeader = By.xpath("//h1/span[@class='maintext']");
	
	
	// Actions
	public String getOrderHistoryPageTitle() {
		return driver.getTitle();
	}
	
	public String getOrderHistoryPageHeader() {
		return driver.findElement(orderHistoryPageHeader).getText();
	}
}
