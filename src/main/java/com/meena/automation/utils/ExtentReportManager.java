package com.meena.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	static ExtentReports extentReport;

	public static ExtentReports getExtentReport() {
		if(extentReport==null) {
			ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/AutomationReports.html" );
			extentReport = new ExtentReports();
			extentReport.attachReporter(extentSparkReporter);

			extentReport.setSystemInfo("Project", "QA Automation Framework");
			extentReport.setSystemInfo("Tester", "Meena");
		}

		return extentReport;
	}
}