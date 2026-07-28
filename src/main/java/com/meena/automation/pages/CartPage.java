package com.meena.automation.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.internal.BaseTestMethod;

import com.meena.automation.utils.WaitUtils;

public class CartPage  {
	
	WaitUtils waitUtils;
	private WebDriver driver;

	public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.waitUtils=new WaitUtils(driver);
    }
	
	@FindBy(xpath = "(//*[text()='Add to cart'])[1]")
	public static WebElement addToCart;

	@FindBy(xpath = "//*[text()='Your product has been added to cart.']")
	public static WebElement successMessage;

	@FindBy(xpath = "//*[text()='Continue Shopping']")
	public static WebElement continueShopping;

	@FindBy(xpath = "//*[text()=' Cart']")
	public static WebElement cart;

	@FindBy(xpath = "//td[@class='cart_description']//h4")
	public static WebElement cartItemName;
	
	@FindBy(xpath = "//td[@class='cart_quantity']")
	public static WebElement cartQuantity;
	
	@FindBy(xpath = "//td[@class='cart_price']")
	public static WebElement productPrice;
	
	@FindBy(xpath = "//a[@class=\'cart_quantity_delete\']")
	public static WebElement RemoveProduct;
	
	@FindBy(id="empty_cart")
	public static WebElement emptyCart;
	
	public void openCart() {
		waitUtils.waitForClickable(cart);
		cart.click();
	}

	public void addProductToCart() throws InterruptedException {
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", addToCart);
		waitUtils.waitForClickable(addToCart);
		addToCart.click();
		waitUtils.waitForClickable(continueShopping);
	}
	
	public void goToCart() throws InterruptedException {
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", cart);
		waitUtils.waitForClickable(cart);
		cart.click();
		
	}
	
	
	
	public boolean isSuccessMessageDisplayed() {
		return successMessage.isDisplayed();
	}
	
	public void clickContinueShopping(){
		waitUtils.waitForClickable(continueShopping);
	    continueShopping.click();
	}
	
	public String getCartItemName(){
	    return cartItemName.getText();
	}
	
	public String getProductPrice(){
	    return productPrice.getText();
	}
	
	public String getCartQuantity(){
	    return cartQuantity.getText();
	}
	
	public void removeProduct(){
	    RemoveProduct.click();
	    waitUtils.waitForVisibility(emptyCart);
	}
	
	public boolean isCartEmpty() {
		return emptyCart.isDisplayed();
	}
	
	public void clearCartIfProductExists(){
	    if(isCartEmpty()==false){
	    	waitUtils.waitForClickable(RemoveProduct);
	        RemoveProduct.click();
	        waitUtils.waitForVisibility(emptyCart);
	    }
	}

}
