package com.ui.listeners;

import java.util.Arrays;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestNGListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.ui.tests.TestBase;
import com.utility.BrowserUtility;
import com.utility.ExtentReporterUtility;
import com.utility.LoggerUtility;

public class ITestListener implements ITestNGListener {
	Logger logger = LoggerUtility.getLogger(this.getClass());

	// 3 classes required for Extent report
	ExtentSparkReporter extentSparkReporter; // provide with functionality to create html file (look/styling...)
	ExtentReports extentReports; // heavy-lifting (data that needs to be dumped to be html file) /dumping the data
	ExtentTest extentTest; // store info about tests(which TC ran..)

	public void onTestStart(ITestResult result) {
		logger.info(result.getMethod().getMethodName());
		logger.info(result.getMethod().getDescription());
		logger.info(Arrays.toString(result.getMethod().getGroups()));

		//extentTest = extentReports.createTest(result.getMethod().getMethodName());
		ExtentReporterUtility.createTest(result.getMethod().getMethodName());
	}

	public void onTestSuccess(ITestResult result) {
		logger.info(result.getMethod().getMethodName() + " " + "PASSED");

		ExtentReporterUtility.getTest().log(Status.PASS, result.getMethod().getMethodName() + " " + "PASSED");

	}

	public void onTestFailure(ITestResult result) {
		logger.info(result.getMethod().getMethodName() + " " + "FAILED");
		logger.info(result.getThrowable().getMessage());
		ExtentReporterUtility.getTest().log(Status.FAIL, result.getMethod().getMethodName() + " " + "FAILED");
		
		Object testbase = result.getInstance();  //refernce of test class
		BrowserUtility browserutility=((TestBase)testbase).getInstance();
		String screenshotpath=browserutility.takeScreenshot(result.getMethod().getMethodName());
		logger.info("Attaching the Screenshot to the HTML file");
		ExtentReporterUtility.getTest().addScreenCaptureFromPath(screenshotpath);
		
	}

	public void onTestSkipped(ITestResult result) {
		logger.warn(result.getMethod().getMethodName() + " " + "SKIPPED");
		ExtentReporterUtility.getTest().log(Status.SKIP, result.getMethod().getMethodName() + " " + "SKIPPED");

	}

	public void onStart(ITestContext con) { // called when test suite starts for execution
		logger.info("---------test suite started-------");
		ExtentReporterUtility.setupSparkrepporter("report.html");
	}

	public void onFinished(ITestContext con) {
		logger.info("---------test suite completed-------");
		ExtentReporterUtility.flushReport(); // code for extent report
	}

}
