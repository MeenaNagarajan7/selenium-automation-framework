package com.meena.automation.utils;

import java.io.File;
import java.io.IOException;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.latest.page.model.Screenshot;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtils {

	public static void takeScreenshot(WebDriver driver, String testName) throws IOException, InterruptedException  {
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
		File destinationFile=new File(System.getProperty("user.dir")+"/screenshots/"+testName+"_" + System.currentTimeMillis()+".png");
		
		FileHandler.copy(sourceFile, destinationFile);
		System.out.println("File exists after copy: " 
                + destinationFile.exists());
	}

}
