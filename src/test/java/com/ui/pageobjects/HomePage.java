package com.ui.pageobjects;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constants.Browser;
import com.constants.ENV;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;
import com.utility.PropertyUtils;


public final class HomePage extends BrowserUtility {
	Logger logger = LoggerUtility.getLogger(this.getClass());
	LoginPage loginpage;
	
	private static final By signInLink = By.xpath("//a[contains(text(),'Sign in')]");
	
	public HomePage(Browser browserName, boolean isHeadless) {
		super(browserName,isHeadless);
//		goToWebsite("http://www.automationpractice.pl/index.php");
		goToWebsite(PropertyUtils.propertyLoader(ENV.QA, "URL"));
	}
	
	public HomePage(WebDriver driver) {
		super(driver);
//		goToWebsite("http://www.automationpractice.pl/index.php");
		goToWebsite(PropertyUtils.propertyLoader(ENV.QA, "URL"));
	}

	
	public LoginPage goToLoginPage() {
		logger.info("Navigating to Homepage of the website----");
		clickOnElement(signInLink);
		loginpage = new LoginPage(getDriver());
		return loginpage;
	}
}
