package com.ui.tests;


import static com.constants.Browser.*;
import com.ui.pageobjects.HomePage;
import com.ui.pageobjects.LoginPage;

public class LoginTests {
	public static void main(String args[]) {
		
//		//issues- hard coding, duplicate, test data attached to scripts, naming convention, exception handling, synchronization, 
//		//use explicit waits instead of driver.findElement as it will not wait for element
//		WebDriver driver= new ChromeDriver();
//		driver.manage().window().maximize();
//		
		//---------------------------This code is before marking utility class as abstarct class---
//		driver.findElement(By.xpath("//a[contains(text(),\"Sign in\")]")).click();
//		driver.findElement(By.id("email")).sendKeys("cagew74825@mardiek.com");
//		driver.findElement(By.id("passwd")).sendKeys("password");
//		driver.findElement(By.id("SubmitLogin")).click();

		
//		BrowserUtility browserUtility = new BrowserUtility(driver);
//		browserUtility.goToWebsite("http://www.automationpractice.pl/index.php");
//		browserUtility.maximized();
//		
//		By signInButton=By.xpath("//a[contains(text(),\"Sign in\")]");
//		By emailAddress =By.id("email");
//		By password =By.id("passwd");
//		By submitButton = By.id("SubmitLogin");
//				
//		browserUtility.clickOnElement(signInButton);
//		browserUtility.enterText(emailAddress, "cagew74825@mardiek.com");
//		browserUtility.enterText(password, "password");
//		browserUtility.clickOnElement(submitButton);
		//driver.close();
		
		//-------------------------------------------------
            HomePage homepage = new HomePage(CHROME);
            LoginPage loginpage = homepage.goToLoginPage();
            String usernameText = loginpage.loginWithValidCreds("cagew74825@mardiek.com", "password").getUserName();
            System.out.println("Logged in User is having username as ---" + usernameText);
	}

}
