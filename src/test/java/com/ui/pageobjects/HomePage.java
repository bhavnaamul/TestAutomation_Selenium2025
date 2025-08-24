package com.ui.pageobjects;

import org.openqa.selenium.By;

import com.constants.Browser;
import com.utility.BrowserUtility;

public final class HomePage extends BrowserUtility {
	
	LoginPage loginpage;
	
	private static final By signInLink = By.xpath("//a[contains(text(),'Sign in')]");
	
	public HomePage(Browser browserName) {
		super(browserName);
		goToWebsite("http://www.automationpractice.pl/index.php");
	}

	
	public LoginPage goToLoginPage() {
		clickOnElement(signInLink);
		loginpage = new LoginPage(getDriver());
		return loginpage;
	}
}
