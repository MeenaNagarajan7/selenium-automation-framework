package com.meena.automation.test.ui;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.meena.automation.pages.RegistrationPage;
import com.meena.automation.test.base.BaseTest;
import com.meena.automation.utils.TestDataProvider;

import junit.framework.Assert;

public class RegistrationTest extends BaseTest {

	@Test (dataProvider = "registrationData", dataProviderClass = TestDataProvider.class)
	public static void verifyUserRegistration(String name, 
			String email,
			String password,
            String firstName,
            String lastName,
            String address,
            String country,
            String state,
            String city,
            String zipcode,
            String mobile) {
		RegistrationPage registrationPage = new RegistrationPage(driver);

		registrationPage.enterSignupDetails( name, email );
		
		//Perform Registration steps
		registrationPage.completeRegistration(
	            email,
	            firstName,
	            lastName,
	            address,
	            country,
	            state,
	            city,
	            zipcode,
	            mobile );

		//Verify account creation
		Assert.assertTrue(registrationPage.isSuccessMessageDisplayed());

	}

}
