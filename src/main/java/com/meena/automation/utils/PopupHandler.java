package com.meena.automation.utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PopupHandler {

	private WebDriver driver;


	public void handlePopup(WebDriver driver){

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		try {
			List<WebElement> frames = driver.findElements(By.xpath("//iframe[starts-with(@id,'aswift_')]"));
			for(WebElement frame : frames) {
				driver.switchTo().frame(frame);
				if(driver.findElements(By.xpath("//*[text()='Close']")).size() > 0) 
				{
					driver.findElement(By.xpath("//*[text()='Close']")).click();
					System.out.println("Popup closed");
					break;
				}
				driver.switchTo().defaultContent();
			}
		}
		catch(Exception e) {
			System.out.println("Popup not handled: " + e.getMessage());
		}
		
	}
}


