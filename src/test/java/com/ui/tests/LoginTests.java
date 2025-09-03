package com.ui.tests;


import static org.testng.Assert.assertEquals;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.constants.ENV;
import com.utility.PropertyUtils;

@Listeners(com.ui.listeners.ITestListener.class)
public class LoginTests extends TestBase{
	 //note- when executing normally n not using tetsng.xml, will get  
	//Parameter 'browser' is required by BeforeMethod on method setup but has not been marked @Optional or defined
//it means need to provide parameters default values to execute tests otherwise will get error
	//so need to provide @optional tag  in the setup method where parameters are used
	
            @Test(description = "verify valid credential testcase" , groups = {"e2e","sanity"}, enabled = true)
            public void validCredential() {            	
            	assertEquals(homepage.goToLoginPage().loginWithValidCreds(PropertyUtils.propertyLoader(ENV.QA, "emailAddress"), PropertyUtils.propertyLoader(ENV.QA, "Password")).getUserName(), "Nicolas Cage");
            }
            
            
//            @Test(description = "verify invalid credential tets case" , groups = {"e2e","sanity"}, enabled = true)
//            public void invalidCredential() {
//                  	assertEquals(homepage.goToLoginPage().loginWithValidCreds(PropertyUtils.propertyLoader(ENV.QA, "emailAddress"), PropertyUtils.propertyLoader(ENV.QA, "IncorrectPassword")).getUserName(), "Incorrect");
//
//            }
            
        

}
//-------------------------------------------------
//    HomePage homepage = new HomePage(CHROME);
//    LoginPage loginpage = homepage.goToLoginPage();
//    String usernameText = loginpage.loginWithValidCreds("cagew74825@mardiek.com", "password").getUserName();
//    System.out.println("Logged in User is having username as ---" + usernameText);
//}