package com.meena.automation.test.ui;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.meena.automation.pages.CartPage;
import com.meena.automation.pages.LoginPage;
import com.meena.automation.pages.ProductsPage;
import com.meena.automation.test.base.BaseTest;
import com.meena.automation.utils.PopupHandler;
import com.meena.automation.utils.TestDataProvider;

import java.awt.Checkbox;

public class CartTest extends BaseTest{

	@BeforeMethod
	public void loginBeforeTest() throws InterruptedException {
		validLogin();
		ProductsPage productsPage = new ProductsPage(driver);
		productsPage.openProducts();
		PopupHandler popupHandler = new PopupHandler();
		popupHandler.handlePopup(driver);
	}


	@Test
	public void verifyAddProductToCart() throws InterruptedException {
		ProductsPage productsPage = new ProductsPage(driver);
		productsPage.searchProduct("Blue Top");
		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
				
		Assert.assertTrue(cartPage.isSuccessMessageDisplayed());
		cartPage.clickContinueShopping();
	}

	@Test
	public void verifyProductAddedToCart() throws InterruptedException {
		ProductsPage productPage=new ProductsPage(driver);
		String expectedProductName="Blue Top";
		productPage.searchProduct(expectedProductName);
		
		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
		cartPage.clickContinueShopping();
		cartPage.goToCart();
		
		String ItemName=cartPage.getCartItemName();

		Assert.assertEquals(ItemName, expectedProductName, "Product name mismatch in cart");
	}

	@Test
	public void verifyProductQuantityInCart() throws InterruptedException {
		ProductsPage productPage=new ProductsPage(driver);
		productPage.searchProduct("Blue Top");
		
		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
		cartPage.clickContinueShopping();
		cartPage.goToCart();
		
		Assert.assertEquals(cartPage.getCartQuantity(),"1","Product quantity is not correct");
	}

	@Test
	public void verifyProductPriceInCart() throws InterruptedException {
		ProductsPage productPage=new ProductsPage(driver);
		productPage.searchProduct("Blue Top");

		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
		cartPage.clickContinueShopping();
		cartPage.goToCart();
		
		Assert.assertEquals(cartPage.getProductPrice(),"Rs. 500", "Product price is  not correct");
	}

	@Test
	public void verifyRemoveProductFromCart() throws InterruptedException {
		ProductsPage productPage=new ProductsPage(driver);
		productPage.searchProduct("Blue Top");
		CartPage cartPage=new CartPage(driver);
		cartPage.addProductToCart();
		cartPage.clickContinueShopping();
		cartPage.goToCart();
		cartPage.removeProduct();
	

		Assert.assertTrue(cartPage.isCartEmpty());
	}

	@AfterMethod
	public void clearCart() throws InterruptedException {
		CartPage cartPage=new CartPage(driver);
		cartPage.goToCart();
		cartPage.clearCartIfProductExists();
	}
}
