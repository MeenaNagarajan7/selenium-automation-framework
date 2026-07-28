package com.meena.automation.test.listeners;


import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.meena.automation.test.base.BaseTest;
import com.meena.automation.utils.ExtentReportManager;
import com.meena.automation.utils.ScreenshotUtils;

public class TestListener implements ITestListener {
	
	ExtentReports extentReport= ExtentReportManager.getExtentReport();
	ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
		test= extentReport.createTest(result.getName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("TestPassed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.fail(result.getThrowable());
		
		String testName=result.getName();
		
		System.out.println("failed test:"+ testName);
		try {
			Thread.sleep(3000);
			ScreenshotUtils.takeScreenshot(BaseTest.driver, testName);
		} catch (IOException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	@Override
	public void onFinish(ITestContext context) {
		
		extentReport.flush();
	}

}
