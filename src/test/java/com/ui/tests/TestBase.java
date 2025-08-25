package com.ui.tests;

import static com.constants.Browser.CHROME;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;

import com.ui.pageobjects.HomePage;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;

public class TestBase {
	 protected HomePage homepage ;
     Logger logger=LoggerUtility.getLogger(this.getClass());
   
     
	  @BeforeMethod(description = "load homepage of the website") 
      public void setup() {
//    	  homepage = new HomePage(CHROME,true) //execute in headless mode
    	  homepage = new HomePage(CHROME,false);

      }
	  
	  public BrowserUtility getInstance() {
		  return homepage;           //returning parent class
	  }
}
