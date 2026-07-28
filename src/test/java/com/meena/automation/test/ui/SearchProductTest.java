package com.meena.automation.test.ui;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.meena.automation.pages.ProductsPage;
import com.meena.automation.test.base.BaseTest;
import com.meena.automation.utils.PopupHandler;

import junit.framework.Assert;

public class SearchProductTest extends BaseTest {
	
	@BeforeMethod
	public void openProductsPage(){
		ProductsPage productsPage=new ProductsPage(driver);
	    productsPage.openProducts();
	    PopupHandler popupHandler=new PopupHandler();
	    popupHandler.handlePopup(driver);
	}

	@Test
	public void verifySearchProductWithValidName() throws InterruptedException {
		ProductsPage productsPage=new ProductsPage(driver);
		productsPage.searchProduct("Blue Top");
		
		Assert.assertTrue(productsPage.searchedProducts.isDisplayed());
	}
	@Test
	public void verifySearchWithInvalidProduct() throws InterruptedException {
		ProductsPage productsPage=new ProductsPage(driver);
		productsPage.searchProduct("1234");
		int productCount=productsPage.numberOfProducts.size();

		Assert.assertTrue(productCount == 0);
	}
	@Test
	public void verifySearchWithPartialProductName() throws InterruptedException {
		ProductsPage productsPage=new ProductsPage(driver);
		productsPage.searchProduct("Top");

		Assert.assertTrue(productsPage.searchedProducts.isDisplayed());	
	}
	@Test
	public void verifyMultipleSearchResultsDisplayed() throws InterruptedException {
		ProductsPage productsPage=new ProductsPage(driver);
		productsPage.searchProduct("Top");
		int productCount=productsPage.numberOfProducts.size();
		
		Assert.assertTrue(productCount > 0);
	} 
}
