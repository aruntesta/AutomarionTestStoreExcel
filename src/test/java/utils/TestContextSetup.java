package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageObjects.PageObjectManager;

public class TestContextSetup {
	public TestBase testBase;
	public WebDriver driver;
	public PageObjectManager pageObjectManager;
	public GenericUtils genericUtils;
	public ExcelUtils excelUtils;


	public TestContextSetup() throws IOException {
		
		testBase = new TestBase();
		driver = testBase.WebDriverManager();
		genericUtils = new GenericUtils(driver);
		pageObjectManager = new PageObjectManager(driver, genericUtils);
	    excelUtils = new ExcelUtils("src/test/resources/TestData/Testing.xlsx");

	} 
}
