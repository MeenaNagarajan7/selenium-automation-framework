package com.meena.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.meena.automation.utils.WaitUtils;

public class PaymentPage {
	
	WaitUtils waitUtils;
	
	public PaymentPage(WebDriver driver) {
	    PageFactory.initElements(driver, this);
	    this.waitUtils=new WaitUtils(driver);
	    
	}
	
	@FindBy(name = "name_on_card")
	public static WebElement name;
	
	@FindBy(name = "card_number")
	public static WebElement cardNo;
	
	@FindBy(name = "cvc")
	public static WebElement cvc;
	
	@FindBy(name = "expiry_year")
	public static WebElement expireYear;
	
	@FindBy(name = "expiry_month")
	public static WebElement expireMonth;
	
	@FindBy(id = "submit")
	public static WebElement submitButton;
	
	@FindBy(xpath = "//*[text()='Order Placed!']")
	public static WebElement successMessage;
	
	@FindBy(xpath = "//*[text()='Download Invoice']")
	public static WebElement downloadInvoiceButton;
	
	
	public void enterPaymentDetails(String nameOnCard, 
			String cardNumber,
			String CVV,
			String expiryMonth,
			String expiryYear) throws InterruptedException {
		waitUtils.waitForClickable(name);
		name.click();
		name.clear();
		name.sendKeys(nameOnCard);
		waitUtils.waitForClickable(cardNo);
		cardNo.click();
		cardNo.clear();
		cardNo.sendKeys(cardNumber);
		waitUtils.waitForClickable(cvc);
		cvc.click();
		cvc.clear();
		cvc.sendKeys(CVV);
		waitUtils.waitForClickable(expireMonth);
		expireMonth.click();
		expireMonth.clear();
		expireMonth.sendKeys(expiryMonth);
		waitUtils.waitForClickable(expireYear);
		expireYear.click();
		expireYear.clear();
		expireYear.sendKeys(expiryYear);
		waitUtils.waitForClickable(submitButton);
		 submitButton.click();

	}
		
	public boolean isSuccessMessageDisplayed() {
		return successMessage.isDisplayed();
	}
	
	public boolean isdownloadInvoiceDisplayed() {
		return downloadInvoiceButton.isDisplayed();
	}
	
	public String getNameOnCardValidationMessage() {
		String validationMessage=name.getAttribute("validationMessage");
		return validationMessage;
	}
	
	public String getCardNumberValidationMessage() {
		String validationMessage=cardNo.getAttribute("validationMessage");
		return validationMessage;
	}
	
	public String getCVVValidationMessage() {
		String validationMessage=cvc.getAttribute("validationMessage");
		return validationMessage;
	}
	
	public String getExpityMonthValidationMessage() {
		String validationMessage=expireMonth.getAttribute("validationMessage");
		return validationMessage;
	}
	
	public String getExpityYearValidationMessage() {
		String validationMessage=expireYear.getAttribute("validationMessage");
		return validationMessage;
	}

	}


