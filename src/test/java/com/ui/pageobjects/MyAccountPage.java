package com.ui.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.BrowserUtility;

public class MyAccountPage extends BrowserUtility {
	

	public MyAccountPage(WebDriver d) {
		super(d);
	}
	

	private static final By USERNAME_LINKTEXT = By.cssSelector("a[class=\"account\"] span");
	
	
	public String getUserName() {
		return getVisibleText(USERNAME_LINKTEXT);
		
}


}
