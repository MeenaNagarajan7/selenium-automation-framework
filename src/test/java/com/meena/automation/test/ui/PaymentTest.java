package com.meena.automation.test.ui;

import org.testng.Assert;
import java.awt.Checkbox;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.meena.automation.pages.CartPage;
import com.meena.automation.pages.CheckoutPage;
import com.meena.automation.pages.PaymentPage;
import com.meena.automation.pages.ProductsPage;
import com.meena.automation.test.base.BaseTest;
import com.meena.automation.utils.PopupHandler;
import com.meena.automation.utils.TestDataProvider;

public class PaymentTest extends BaseTest {
	
	@BeforeMethod
	public void verifyValidLogin() throws InterruptedException {
		validLogin();
		
		ProductsPage productPage=new ProductsPage(driver);
		productPage.openProducts();
		PopupHandler popupHandler = new PopupHandler();
		popupHandler.handlePopup(driver);
		productPage.searchProduct("Blue Top");
		
		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
		cartPage.clickContinueShopping();
		cartPage.goToCart();
	}

	/*@Test
	public void verifySuccessfulPlaceOrder() throws InterruptedException {
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.proceedToCheckout();
		checkoutPage.placeOrder();
		
		PaymentPage paymentPage=new PaymentPage();
		paymentPage.enterPaymentDetails("Meow", "123456789", "321", "02", "2050");
		Thread.sleep(3000);
		paymentPage.payAndConfirmOrder();
	    Thread.sleep(3000);

		Assert.assertTrue(paymentPage.isSuccessMessageDisplayed());
		Assert.assertTrue(paymentPage.isdownloadInvoiceDisplayed());
	}*/
	
	
	@Test(dataProvider="paymentData", dataProviderClass=TestDataProvider.class)
	public void verifyPayment(String nameOnCard,String cardNumber,String CVV,String expiryMonth,String expiryYear,String testCase,String result) throws InterruptedException 
	{
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.proceedToCheckout();
		checkoutPage.placeOrder();
		PaymentPage paymentPage=new PaymentPage(driver);
		paymentPage.enterPaymentDetails(nameOnCard, cardNumber, CVV, expiryMonth, expiryYear);
		switch(testCase) {
		case "ValidPayment":
			Assert.assertTrue(paymentPage.isSuccessMessageDisplayed());
			Assert.assertTrue(paymentPage.isdownloadInvoiceDisplayed());
			break;
		case "EmptyPayment":
			Assert.assertEquals(paymentPage.getNameOnCardValidationMessage(),result);
			break;
		case "MissingCardName":
			Assert.assertEquals(paymentPage.getNameOnCardValidationMessage(),result);
			break;
		case "MissingCardNumber":
			Assert.assertEquals(paymentPage.getCardNumberValidationMessage(),result);
			break;
		case "MissingCVV":
			Assert.assertEquals(paymentPage.getCVVValidationMessage(),result);
			break;
		case "MissingExpiryMonth":
			Assert.assertEquals(paymentPage.getExpityMonthValidationMessage(),result);
			break;
		case "MissingExpiryYear":
			Assert.assertEquals(paymentPage.getExpityYearValidationMessage(),result);
			break;
		}
	}
	

	}


