package com.meena.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.meena.automation.utils.WaitUtils;

public class ProductsPage {
	
	WebDriver driver;
	WaitUtils waitUtils;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils=new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }
	
	@FindBy(xpath = "//a[contains(.,'Products')]")
	public static WebElement productButton;

	@FindBy(id = "search_product")
	public static WebElement searchTextbox;

	@FindBy(id = "submit_search")
	public static WebElement searchButton;

	@FindBy(className = "product-image-wrapper")
	public static List<WebElement> numberOfProducts;

	@FindBy(className = "features_items")
	public static WebElement searchedProducts;
	
	@FindBy(xpath = "(//div[@class='product-image-wrapper']//p)[1]")
	public WebElement itemName;
	
	public void openProducts() {
		waitUtils.waitForClickable(productButton);
		productButton.click();
	}
	
	public void searchProduct(String productName) {
		waitUtils.waitForVisibility(searchTextbox);
		searchTextbox.sendKeys(productName);
		waitUtils.waitForClickable(searchButton);
		searchButton.click();
	}
	
	public String getProductName() {
		waitUtils.waitForVisibility(itemName);
		return itemName.getText();
	}
	
}
