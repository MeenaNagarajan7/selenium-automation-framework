package com.meena.automation.test.ui;


import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.meena.automation.pages.LoginPage;
import com.meena.automation.test.base.BaseTest;

import com.meena.automation.utils.TestDataProvider;




public class LoginTest extends BaseTest {

	@Test(dataProvider="loginData", dataProviderClass=TestDataProvider.class)
	public void verifyLogin(String emailID,String passwordvalue,String testType,String expectedResult) throws InterruptedException {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login(emailID, passwordvalue);
		switch(testType) {
		case "VALID_LOGIN":
			Assert.assertTrue(loginPage.isHomePageDisplayed());
			break;
		case "INVALID_PASSWORD":
			Assert.assertTrue(loginPage.errorMessage.isDisplayed());
			break;
		case "EMPTY_USERNAME":
			Assert.assertEquals(loginPage.getEmailValidationMessage(),expectedResult);
			break;
		case "EMPTY_PASSWORD":
			Assert.assertEquals(loginPage.getPasswordValidationMessage(),expectedResult);
			break;
		}}
	
	@Test
	public void verifyLoginPageElements() {
		PageFactory.initElements(driver, LoginPage.class);
		Assert.assertTrue(LoginPage.email.isDisplayed());
		Assert.assertTrue(LoginPage.password.isDisplayed());
		Assert.assertTrue(LoginPage.LoginButton.isDisplayed());
		Assert.assertTrue(LoginPage.loginHeader.isDisplayed());
	}


}
