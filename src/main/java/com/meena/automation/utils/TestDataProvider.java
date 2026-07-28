package com.meena.automation.utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;


public class TestDataProvider {

	@DataProvider(name="loginData")
	public Object[][] loginData() throws IOException{

		ExcelUtils excelUtils=new ExcelUtils();
		excelUtils.readExcel();

		Object[][] data = new Object[excelUtils.emailID.size()][4];

		for(int i=0;i<excelUtils.emailID.size();i++) {
			data[i][0] = excelUtils.emailID.get(i);
			data[i][1] = excelUtils.passwordvalue.get(i);
			data[i][2] = excelUtils.testType.get(i);
			data[i][3] = excelUtils.expectedResult.get(i);
		}

		return data;

	}

	
	@DataProvider(name="paymentData")
	public Object[][] paymentData() throws IOException{

		ExcelUtils excelUtils=new ExcelUtils();
		excelUtils.readPaymentDetails();

		Object[][] data = new Object[excelUtils.cardNumber.size()][7];

		for(int i=0;i<excelUtils.cardNumber.size();i++) {
			data[i][0] = excelUtils.nameOnCard.get(i);
			data[i][1] = excelUtils.cardNumber.get(i);
			data[i][2] = excelUtils.CVV.get(i);
			data[i][3] = excelUtils.expiryMonth.get(i);
			data[i][4] = excelUtils.expiryYear.get(i);
			data[i][5] = excelUtils.testCase.get(i);
			data[i][6] = excelUtils.result.get(i);
		}

		return data;

	}
	
	@DataProvider(name="registrationData")
	public Object[][] registrationData() throws IOException{

		ExcelUtils excelUtils=new ExcelUtils();
		excelUtils.readRegistrationData();

		Object[][] data = new Object[excelUtils.name.size()][11];

		for(int i=0;i<excelUtils.name.size();i++) {
			data[i][0] = excelUtils.name.get(i);
			data[i][1] = excelUtils.email.get(i);
			data[i][2] = excelUtils.password.get(i);
			data[i][3] = excelUtils.firstName.get(i);
			data[i][4] = excelUtils.lastName.get(i);
			data[i][5] = excelUtils.address.get(i);
			data[i][6] = excelUtils.country.get(i);
			data[i][7] = excelUtils.state.get(i);
			data[i][8] = excelUtils.city.get(i);
			data[i][9] = excelUtils.zipcode.get(i);
			data[i][10] = excelUtils.mobile.get(i);
		}

		return data;

	}

}
