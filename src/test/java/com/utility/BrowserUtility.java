package com.utility;

import java.awt.HeadlessException;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.constants.Browser;

public class BrowserUtility {

	private static ThreadLocal<WebDriver> driver=new ThreadLocal<WebDriver>();  //instance variable  //for parallel execution
	
	Logger logger = LoggerUtility.getLogger(this.getClass());

	public WebDriver getDriver() {
		return driver.get();
	}

	public BrowserUtility(WebDriver d) {
		super();
		this.driver.set(d);
	}
	
	public BrowserUtility(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			driver.set(new ChromeDriver());
		}else if(browserName.equalsIgnoreCase("firefox")) {
			driver.set(new FirefoxDriver());
		}
		else {
			System.out.println("Invallid browser name--");
		}
	}
	
	public BrowserUtility(Browser browserName,boolean isHeadless) {
		if(browserName == Browser.CHROME ) {
			if(isHeadless) {
			ChromeOptions option = new ChromeOptions();
			option.addArguments("--headless");
			option.addArguments("--window-size=1920,1080"); //full screen mode
			driver.set( new ChromeDriver(option));
			}else {
				driver.set(new ChromeDriver());
			}
		}else if(browserName == Browser.EDGE) {
			if(isHeadless) {
				EdgeOptions option = new EdgeOptions();
				option.addArguments("--headless=old");
				option.addArguments("disabled-gpu");
			    driver.set(new EdgeDriver(option));
		}else {
			driver.set(new EdgeDriver());
			}
		}else if(browserName == Browser.FIREFOX) {
			  if(isHeadless) {
				FirefoxOptions option = new FirefoxOptions();
				option.addArguments("--headless=old");
				option.addArguments("disabled-gpu");
			    driver.set(new FirefoxDriver(option));
			    }else {  driver.set(new FirefoxDriver());
		    }		
		}
		else {
			System.out.println("Invallid browser name--");
		}
	}
	
	public void goToWebsite(String url) {
		logger.info("Launching the application--------");
		driver.get().get(url);
	}
	
	public void maximized(){
		logger.info("Mazimizsing the window--------");
      driver.get().manage().window().maximize();
	}
	
	public void close(){
		logger.info("MaClosing the window--------");
      driver.get().close();
	}
	public void clickOnElement(By element) {
		logger.info("performing click operation on the application---------");
		driver.get().findElement(element).click();		
	}
	
	public void enterText(By locator,String text) {
		logger.info("entering text in the field---------");
		WebElement element = driver.get().findElement(locator);
		element.sendKeys(text);
	}
	
	public String getVisibleText(By locator) {
		logger.info("get the visible text of the field---------");
		WebElement element = driver.get().findElement(locator);
		return element.getText();
	}
	
	public String takeScreenshot(String name) {
		TakesScreenshot srnchot = (TakesScreenshot) driver.get();
		File dest  = srnchot.getScreenshotAs(OutputType.FILE);
		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("HH-mm-ss");
		String timeStamp = format.format(date);
		String path=System.getProperty("user.dir")+"\\screenshots\\"+name+"_"+timeStamp+".png";
		File file = new File(path);
		try {
			FileUtils.copyFile(dest, file);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return path;
	}
	
	
}
