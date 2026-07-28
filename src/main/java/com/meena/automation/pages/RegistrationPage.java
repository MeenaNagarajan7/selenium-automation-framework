package com.meena.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {

	WebDriver driver;
	
	public RegistrationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name="name")
	public static WebElement username;

	@FindBy(xpath = "//*[@data-qa='signup-name']/following::input[@name='email']")
	public static WebElement emailid;

	@FindBy(xpath = "//*[text()='Signup']")
	public static WebElement signup;

	@FindBy(xpath = "//*[@value='Mr']")
	public static WebElement TitleMr;

	@FindBy(xpath = "//*[@value='Mrs']")
	public static WebElement TitleMrs;

	@FindBy(xpath = "//*[@data-qa='name']")
	public static WebElement name;

	@FindBy(id = "email")
	public static WebElement email;

	@FindBy(xpath = "//*[@data-qa='password']")
	public static WebElement passwordField;

	@FindBy(name="first_name")
	public static WebElement firstname; 

	@FindBy(name="last_name")
	public static WebElement lastname;  

	@FindBy(xpath = "//*[@data-qa='address']")
	public static WebElement addressField;

	@FindBy(id = "country")
	public static WebElement countryField;

	@FindBy(id = "state")
	public static WebElement stateField;

	@FindBy(id = "city")
	public static WebElement cityField;

	@FindBy(id = "zipcode")
	public static WebElement zipcodeField;

	@FindBy(id = "mobile_number")
	public static WebElement mobilenumberField;

	@FindBy(xpath = "//*[text()='Create Account']")
	public static WebElement createaccount;

	@FindBy(xpath = "//*[text()='Continue']")
	public static WebElement continuebutton;

	@FindBy(xpath = "//*[text()='Account Created!']")
	public static WebElement successmessage;

	public void enterSignupDetails(String name, String email){
        username.sendKeys(name);
        emailid.sendKeys(email);
        signup.click();
    }
	
	public void completeRegistration(
            String password,
            String firstName,
            String lastName,
            String address,
            String country,
            String state,
            String city,
            String zipcode,
            String mobile){

        TitleMrs.click();

        passwordField.sendKeys(password);
        firstname.sendKeys(firstName);
        lastname.sendKeys(lastName);
        addressField.sendKeys(address);

        Select select = new Select(countryField);
        select.selectByValue(country);

        stateField.sendKeys(state);
        cityField.sendKeys(city);
        zipcodeField.sendKeys(zipcode);
        mobilenumberField.sendKeys(mobile);

        createaccount.click();
	}
	
	public boolean isSuccessMessageDisplayed() {
		return successmessage.isDisplayed();
	}
	
}
