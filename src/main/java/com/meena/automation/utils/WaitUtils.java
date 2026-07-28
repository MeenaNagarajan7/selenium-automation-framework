package com.meena.automation.utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
public class WaitUtils {

	WebDriver driver;
	WebDriverWait wait;
	
	public WaitUtils(WebDriver driver) {
		this.driver=driver;
		 wait=new WebDriverWait(driver, Duration.ofSeconds(25));
	}
		
	public void waitForVisibility(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitForClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void waitForTextToBePresent(WebElement element, String text) {
		wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	}
	
	public boolean waitForColor(WebElement element, String expectedColor) {
	    return wait.until(ExpectedConditions.refreshed( ExpectedConditions.attributeToBe(element,"color",expectedColor)));    
	}
	
	public void waitForPageToLoad(WebDriver driver) {
	    wait.until(webDriver ->((JavascriptExecutor) webDriver) .executeScript("return document.readyState") .equals("complete"));
	}
	
	}
