package com.ui.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class MyRetryAnalyzer implements IRetryAnalyzer {

	 private int retryCount = 0;
	    private static final int maxRetryCount = 2; // Retry 2 times

	    @Override
	    public boolean retry(ITestResult result) {
	        if (retryCount < maxRetryCount) {
	            retryCount++;
	            System.out.println("Retrying test " + result.getName() + " | Attempt " + (retryCount + 1));
	            return true; // retry test
	        }
	        return false; // no more retries
	    }

}
