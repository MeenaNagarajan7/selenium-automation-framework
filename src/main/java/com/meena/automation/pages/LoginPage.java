package com.meena.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.meena.automation.utils.TestDataProvider;
import com.meena.automation.utils.WaitUtils;



public class LoginPage {

    WebDriver driver;
	WaitUtils waitUtils;
	
	 public LoginPage(WebDriver driver) {
		  this.driver = driver;
		 PageFactory.initElements(driver, this);
		 waitUtils = new WaitUtils(driver);
	    }

	@FindBy(name = "email")
	public static WebElement email;

	@FindBy(name = "password")
	public static WebElement password;

	@FindBy(xpath  = "//*[text()='Login']")
	public static WebElement LoginButton;

	@FindBy(xpath = "//a[text()=' Home']")
	public static WebElement homeButton;

	@FindBy(xpath = "//*[text()='Your email or password is incorrect!']")
	public static WebElement errorMessage;

	@FindBy(xpath = "//*[text()='Login to your account']")
	public static WebElement loginHeader;

	public boolean isHomePageDisplayed() {
		waitUtils.waitForPageToLoad(driver);
		return waitUtils.waitForColor(homeButton, "rgba(255, 165, 0, 1)")	;
	}

	
	public void login(String emailID, String passwordvalue) throws InterruptedException {
		waitUtils.waitForTextToBePresent(loginHeader, "Login to your account");
		email.sendKeys(emailID);
		password.sendKeys(passwordvalue);
		waitUtils.waitForClickable(LoginButton);
		LoginButton.click();
	}

	public String getEmailValidationMessage() {
		 String validationMessage=LoginPage.email.getAttribute("validationMessage");
		 return validationMessage;
	}

	public String getPasswordValidationMessage() {
		 String validationMessage=LoginPage.password.getAttribute("validationMessage");	
		 return validationMessage;
	}
}
