package com.meena.automation.test.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.meena.automation.pages.HomePage;
import com.meena.automation.pages.LoginPage;
import com.meena.automation.utils.ConfigReader;
import com.meena.automation.utils.WaitUtils;

import junit.framework.Assert;

public class BaseTest {

		public static WebDriver driver;
		
				
	@BeforeMethod
	public  void initialSetUp() throws IOException {
		String browser=ConfigReader.getProperty("browser");
		String driverLocation=ConfigReader.getProperty("driverLocation");
		String baseURL=ConfigReader.getProperty("url");

		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("firefox")){
			System.setProperty("webdriver.gecko.driver", driverLocation);
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.get(baseURL);
	
	}

	public void validLogin() throws InterruptedException {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login("Meenaabc@gmail.com", "user@123");
		Assert.assertTrue(loginPage.isHomePageDisplayed());
	}

	@AfterMethod
	public  void logOutAndExit() {
		
		if(driver != null) {
	        driver.quit();
	    }
			}

}
