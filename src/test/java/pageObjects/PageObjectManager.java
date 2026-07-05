package pageObjects;

import org.openqa.selenium.WebDriver;

import utils.GenericUtils;
import utils.TestContextSetup;

public class PageObjectManager {
	public LoginPage loginPage;
	public WebDriver driver;
	public HeaderSection headerSection;
	public OrderHistoryPage orderHistoryPage;
	public GenericUtils genericUtils;
	
	public PageObjectManager(WebDriver driver, GenericUtils genericUtils) {
		this.driver = driver;
		this.genericUtils = genericUtils;
	}

	public LoginPage getLoginPage() {
		loginPage = new LoginPage(driver, genericUtils);
		return loginPage;
	}
	
	public HeaderSection getHeaderSection() {
		headerSection = new HeaderSection(driver, genericUtils);
		return headerSection;
	}

	public OrderHistoryPage getOrderHistoryPage() {
		orderHistoryPage = new OrderHistoryPage(driver, genericUtils);
		return orderHistoryPage;
	}
}
