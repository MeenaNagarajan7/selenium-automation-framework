package com.meena.automation.test.ui;

import java.awt.Checkbox;


import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.meena.automation.pages.CartPage;
import com.meena.automation.pages.CheckoutPage;
import com.meena.automation.pages.LoginPage;
import com.meena.automation.pages.ProductsPage;
import com.meena.automation.test.base.BaseTest;
import com.meena.automation.test.listeners.TestListener;
import com.meena.automation.utils.PopupHandler;
import org.testng.annotations.Listeners;



public class CheckoutTest extends BaseTest{
	String productName;
	@BeforeMethod
	public void loginBeforeCheckoutTest() throws InterruptedException {
		validLogin();
		
		ProductsPage productPage=new ProductsPage(driver);
		productPage.openProducts();
		PopupHandler popupHandler = new PopupHandler();
		popupHandler.handlePopup(driver);
		productPage.searchProduct("Blue Top");
		 productName=productPage.getProductName();

		
		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
		cartPage.clickContinueShopping();
     	cartPage.goToCart();
	}

	@Test
	public void verifyUserCanProceedToCheckout() throws InterruptedException{
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.proceedToCheckout();

		Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed());
	} 

	@Test
	public void verifyProductDetailsInCheckout() throws InterruptedException {
		
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.proceedToCheckout();

		Assert.assertEquals(checkoutPage.getProductName(), productName);
	}

	@Test
	public void verifyShippingAddressDisplayed() throws InterruptedException {
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.proceedToCheckout();

		Assert.assertTrue(checkoutPage.isAddressDisplayed());
	}


	@Test
	public void verifyCheckoutWithoutProduct() throws InterruptedException {
		CartPage cartPage=new CartPage(driver);
		cartPage.removeProduct();
		CheckoutPage checkoutPage=new CheckoutPage(driver);

		Assert.assertFalse(checkoutPage.isCheckoutPageDisplayed());
	}

	
	@AfterMethod
	public void clearCart() throws InterruptedException {
		CartPage cartPage=new CartPage(driver);
		cartPage.goToCart();
		cartPage.clearCartIfProductExists();
	}

}
