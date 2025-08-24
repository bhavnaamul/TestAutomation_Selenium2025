package com.ui.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.BrowserUtility;

public class LoginPage extends BrowserUtility{
    
		
	public LoginPage(WebDriver d) {
		super(d);
	}
	
	private static final By EMAIL_TEXTBOX = By.id("email");
	private static final By PASSWORD_TEXTBOX = By.id("passwd");
	private static final By SUBMIT_BUTTON = By.id("SubmitLogin");
	
	public MyAccountPage loginWithValidCreds(String u,String p) {
		enterText(EMAIL_TEXTBOX, u);
		enterText(PASSWORD_TEXTBOX, p);
		clickOnElement(SUBMIT_BUTTON);
		MyAccountPage myAccountpage = new MyAccountPage(getDriver());
		return myAccountpage;
}

	
	

}
