package com.ui.tests;

import static com.constants.Browser.CHROME;


import static org.testng.Assert.assertEquals;

import java.util.Map;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pageobjects.HomePage;
import com.ui.pageobjects.LoginPage;

import excelDataProvider.ExcelDataProvider;



@Listeners(com.ui.listeners.ITestListener.class)
public class LoginTests2 extends TestBase{

	
	public class LoginTest {

		@Test(dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class , retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
	          public void loginTest(Map<String, String> data) {
			
			 LoginPage loginpage = homepage.goToLoginPage();
          String usernameText = homepage.goToLoginPage().loginWithValidCreds(data.get("EmailAddress"),data.get("password")).getUserName();
          System.out.println("Logged in User is having username as ---" + usernameText);
          assertEquals(usernameText, "Nicolas Cage");
     	
	    
             
	          }
	}

}
