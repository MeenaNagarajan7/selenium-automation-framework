package com.meena.automation.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.meena.automation.utils.WaitUtils;

public class CheckoutPage {
	private WebDriver driver;
	private WaitUtils waitUtils;

	public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
       this.waitUtils=new WaitUtils(driver);
    }
	
	@FindBy(xpath = "//*[@class='btn btn-default check_out']")
	public static WebElement checkoutButton;
	
	@FindBy(xpath = "//*[text()='Checkout']")
	public static WebElement checkoutPage;
	
	@FindBy(xpath = "//*[text()=' Cart']")
	public static WebElement cart;
	
	@FindBy(xpath = "//a[@href='/product_details/1']")
	public static WebElement checkoutProduct;
	
	@FindBy(id="address_delivery")
	public static WebElement deliveryAddress;
	
	@FindBy(id="address_invoice")
	public static WebElement billingAddress;
	
	@FindBy(xpath = "//a[@href='/payment']")
	public static WebElement placeOrderButton;
	
	
	public void proceedToCheckout() {
		waitUtils.waitForClickable(checkoutButton);
	    checkoutButton.click();
	    waitUtils.waitForVisibility(checkoutPage);
	}

	public boolean isCheckoutPageDisplayed() {
	return	CheckoutPage.checkoutPage.isDisplayed();
	}
	

	public String getProductName() throws InterruptedException {
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", checkoutProduct);
		waitUtils.waitForVisibility(checkoutProduct);
		return checkoutProduct.getText();
	}
	
	public void placeOrder() throws InterruptedException {
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", placeOrderButton);
		waitUtils.waitForClickable(placeOrderButton);
		placeOrderButton.click();
	}
	
	public boolean isAddressDisplayed(){
		return (deliveryAddress.isDisplayed()&&billingAddress.isDisplayed());	
	}
	
	

}
