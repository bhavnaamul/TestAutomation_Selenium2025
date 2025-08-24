package com.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.constants.Browser;

public abstract class BrowserUtility {

	private WebDriver driver;  //instance variable
	
	public WebDriver getDriver() {
		return driver;
	}

	public BrowserUtility(WebDriver d) {
		driver=d;
	}
	
	public BrowserUtility(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else {
			System.out.println("Invallid browser name--");
		}
	}
	
	public BrowserUtility(Browser browserName) {
		if(browserName == Browser.CHROME) {
			driver = new ChromeDriver();
		}else if(browserName == Browser.FIREFOX) {
			driver = new FirefoxDriver();
		}
		else {
			System.out.println("Invallid browser name--");
		}
	}
	
	public void goToWebsite(String url) {
		driver.get(url);
	}
	
	public void maximized(){
      driver.manage().window().maximize();
	}
	
	public void clickOnElement(By element) {
		driver.findElement(element).click();		
	}
	
	public void enterText(By locator,String text) {
		WebElement element = driver.findElement(locator);
		element.sendKeys(text);
	}
	
	public String getVisibleText(By locator) {
		WebElement element = driver.findElement(locator);
		return element.getText();
	}
	
	
}
